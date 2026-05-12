window.addEventListener("load", async () => {
    let token = getCookie("access_token");
    if(!token){
        document.getElementById("status").innerText = "Not logged in"
    }else{
        document.getElementById("status").innerText = "Already logged"
    }

document.getElementById("loginBtn").addEventListener("click", login);
document.getElementById("userInfoBtn").addEventListener("click", getUserInfo);
document.getElementById("subscribeBtn").addEventListener("click", subscribeBtn);


function login() {
    window.location.href = "/login";
}

    function getCookie(name) {
        const value = "; " + document.cookie;
        const parts = value.split("; " + name + "=");
        if (parts.length === 2)
        return parts.pop().split(";").shift();
    }
    async function getUserInfo() {
        const token = getCookie("access_token");

        if (!token) {
            return;
        }
        const response = await fetch("/userinfo", {
            method: "GET",
            headers: {
                "Authorization": "Bearer " + token
            }
        });

        if (!response.ok) {
            return;
        }

        const userInfo = await response.json();

        document.getElementById("userInfo").innerText = JSON.stringify(userInfo, null, 2);
    }

function getWebsocketUrl(){
    const protocol =window.location.protocol === 'https:'? 'wss:': 'ws:';
    return `${protocol}//${window.location.host}`;
}

let isSubscribed = false;
function subscribeBtn(){
    if(isSubscribed){
        unsubscribe();
        document.getElementById("subscribeBtn").innerText = "Subscribe to Updates";
    }else{
        subscribe();
        document.getElementById("subscribeBtn").innerText = "Unsubscribe from Updates";
    }
}

const websocketUrl = getWebsocketUrl();
const root = await protobuf.load("/ticker.proto");

const BinanceTickerMessage = root.lookupType("ticker.BinanceTickerMessage");
let ws;

function subscribe(){
    const token = getCookie('access_token');
    if(!token){
        alert('Please login first');
        return;
    }
    if(!websocketUrl){
        alert('WebSocket configuration not loaded');
        return;
    }

    ws = new WebSocket(`${websocketUrl}/coins?token=${encodeURIComponent(token)}`)
    ws.binaryType = "arraybuffer";
    ws.onopen = function(){
        console.log('Connected to WebSocket');
        isSubscribed = true;
        document.getElementById('status').innerText = 'Connected to WebSocket';
    }

    ws.onmessage = (event) =>{
        console.log(event);
        try {
            const bytes = new Uint8Array(event.data);
            const message = BinanceTickerMessage.decode(bytes);

            const data = {
                coin: message.coin,
                price: message.price,
                timestamp: Number(message.timestamp)
            };
            displayUpdate(data);

        }catch(e){
            console.log('Received text message: ', event.data);
        }
    }

    ws.onclose = function(){
        console.log('Disconnected from WebSocket');
        isSubscribed = false;
        document.getElementById('status').innerText = 'Disconnected from WebSocket';
    }

    ws.onerror = function(error){
        console.error('WebSocket error:', error);
        document.getElementById('status').innerText = 'Disconnected error occurred';
    }

}

function unsubscribe(data){
    if(ws){
        ws.close();
        ws = null;
    }
}

function displayUpdate(data){
    console.log("Displaying data", data);
    const updatesDiv = document.getElementById('updates');
    let updateElement = document.getElementById(`coin-${data.coin}`);
    if(!updateElement){
        updateElement = document.createElement('div');
        updateElement.id = `coin-${data.coin}`;
        updateElement.className = 'price-update';
        updatesDiv.appendChild(updateElement);
    }
    const timestamp = new Date(data.timestamp).toLocaleTimeString();
    updateElement.innerHTML =`
        <strong>${data.coin}</strong>:$${data.price.toFixed(2)}
        <small>(${timestamp})</small>
    `;
}
});



