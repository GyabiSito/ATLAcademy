let id = null;

(async () => {
    document.addEventListener("DOMContentLoaded", async () => {
        loadCustomer();
    });
})();


function loadCustomer() {
    let aux = window.location.href.split('id=');
    if (aux.length > 1) {
        id = aux[1];
        getCustomer(id);
    }
}

function onClickCreate() {
    let customer = {
        id: id,
        firstName: document.getElementById("exampleInputFirstName").value,
        lastName: document.getElementById("exampleInputLastName").value,
        email: document.getElementById("exampleInputEmail").value,
        address: document.getElementById("exampleInputAddress").value
    };
    create(customer);
}

async function create(customer) {
    let url = URL_SERVER + 'customer';
    url += id ? '/' + id : '';
    let config = {
        method: id ? 'PUT' : 'POST',
        body: JSON.stringify(customer),
        headers: {
            'Content-Type': 'application/json'
        }
    };
    await fetch(url, config).then(response => {
        console.log("response: ", response);
        if (response.ok) {
            alert("Cliente creado exitosamente");
            window.location.href = "customers.html";
        } else {
            alert("Error al crear cliente");
        }
    });
}

async function getCustomer(id) {
    let url = URL_SERVER + 'customer/' + id;
    let config = {
        method: 'GET',
        headers: {
            'Content-Type': 'application/json'
        }
    }
    let response = await fetch(url, config).then(response => {
        if (response.ok) {
            return response.json();
        } else {
            alert("Error al obtener cliente");
            return null;
        }
    });
    if (response) {
        document.getElementById("exampleInputFirstName").value = response.firstName;
        document.getElementById("exampleInputLastName").value = response.lastName;
        document.getElementById("exampleInputEmail").value = response.email;
        document.getElementById("exampleInputAddress").value = response.address;
    }
}