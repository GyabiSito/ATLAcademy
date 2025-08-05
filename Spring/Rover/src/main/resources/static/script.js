let url="http://localhost:8082";
createMap();

async function createMap() {
    await refreshRover();

    // Obtener la informacion de los obstaculos
    let obstacleResponse = await fetch(url + '/api/obstacle/', {
        method: 'GET',
        headers: {
            'Content-Type': 'application/json'
        }
    });
    let obstaclesJson = await obstacleResponse.json();

    obstaclesJson.forEach(obstacleJson => {
        createRock(obstacleJson.x, obstacleJson.y);
    });
}

async function refreshRover() {
    let roverResponse = await fetch(url + '/api/rover/', {
        method: 'GET',
        headers: {
            'Content-Type': 'application/json'
        }
    });
    let roverJson = await roverResponse.json();
    
    moveRover(roverJson.x, roverJson.y, roverJson.direction);
}

function moveRover(x, y, direction) {
    const roverElement = document.getElementById("rover");
    const arrowElement = document.getElementById("direction-arrow");
    

    roverElement.style.left = (x * 100) + 'px'
    roverElement.style.top = (y * 100) + 'px';

    arrowElement.style.left = (x * 100 + 35) + 'px'; 
    arrowElement.style.top = (y * 100 + 5) + 'px';   
    

    let rotation = 0;
    switch(direction) {
        case 'NORTH':
            rotation = -90;
            break;
        case 'EAST':
            rotation = 0;   
            break;
        case 'SOUTH':
            rotation = 90; 
            break;
        case 'WEST':
            rotation = 180;
            break;
    }
    arrowElement.style.transform = `rotate(${rotation}deg)`;
    
    playMoveSound();
}

function createRock(x, y) {
    var rock = document.createElement("img");
    rock.setAttribute("src", "images/rock.png");
    rock.setAttribute("class", "rock");
    var container = document.getElementById("container");
    container.appendChild(rock);
    rock.style.left = (x * 100) + 'px'
    rock.style.top = (y * 100) + 'px';
}

var posX = 0;
var posY = 0;

function clickBtnRotateLeft() {
    sendCommand("L");
}

function clickBtnRotateRight() {
    sendCommand("R");
}

async function moveForward() {
    sendCommand("F");
}

function moveBack() {
    sendCommand("B");
}

async function sendCommand(command) {
    let requestBody = {
        "commandList": [command]
    };

    await fetch(url +'/api/rover/command/', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(requestBody)
    });
    await refreshRover();
}

function playMoveSound() {
    var audioElement = document.createElement("audio");
    audioElement.src = "sounds/move.wav";
    audioElement.controls = true;
    audioElement.autoplay = true;
    document.getElementById("container").appendChild(audioElement);
}