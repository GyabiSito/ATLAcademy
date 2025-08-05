const URL_API="http://localhost:8082/api/";

let currentPage = 0;
let totalPages = 0;

(async()=>{

    
    const params = new URLSearchParams(window.location.search);
    const q = params.get('q') || '';
    const page = parseInt(params.get('page')) || 0;
    currentPage = page;
    

    document.getElementById('searchInput').value = q;
    

    const response = await onClickSearch(q, currentPage);
    

    const json = response.content;
    totalPages = response.totalPages;
    currentPage = response.number;
    
   
    document.getElementById('currentPage').textContent = `Página ${currentPage + 1} de ${totalPages}`;

    let html = "";
    for(elem of json){
        html += /*html*/`
        <div class="result">
            <a href="${elem.url}" target="_blank" class="result-title">${elem.title}</a>
            <div class="result-url">${elem.domain}</div>
            <div class="result-desc">${elem.description.substr(0, 150)}...</div>
        </div>
        `
    }
    document.getElementById("results").innerHTML = html;

    updatePaginationControls();
})();

async function onClickSearch(query, page = 0) {
    let url = URL_API + "search?query=" + encodeURIComponent(query) + "&page=" + page;
    console.log("API URL: ", url);
    let response = await fetch(url);
    let json = await response.json();
    console.log("Response JSON: ", json);
    return json;
}

function changePage(direction) {
    const newPage = currentPage + direction;
    if (newPage >= 0 && newPage < totalPages) {
        const params = new URLSearchParams(window.location.search);
        params.set('page', newPage);
        window.location.href = 'results.html?' + params.toString();
    }
}

function updatePaginationControls() {
    const prevButton = document.getElementById('prevPage');
    const nextButton = document.getElementById('nextPage');
    

    if (currentPage <= 0) {
        prevButton.classList.add('disabled');
        prevButton.querySelector('a').style.pointerEvents = 'none';
    } else {
        prevButton.classList.remove('disabled');
        prevButton.querySelector('a').style.pointerEvents = 'auto';
    }
    

    if (currentPage >= totalPages - 1) {
        nextButton.classList.add('disabled');
        nextButton.querySelector('a').style.pointerEvents = 'none';
    } else {
        nextButton.classList.remove('disabled');
        nextButton.querySelector('a').style.pointerEvents = 'auto';
    }
}