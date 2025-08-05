(() => {
    document.addEventListener('DOMContentLoaded', async () => {
        renderCustomers(await getCustomers());
    });
})();

async function getCustomers() {
    let URL = URL_SERVER + 'customers';
    let customers = await fetch(URL).then(response => {
        return response.json();
    }).then(data => {
        console.log("data: ", data);
        return data;
    });
    return customers;

}

function getHtmlRowCustomer(customer) {
    return /*html*/`
    <tr>
        <td>${customer.id}</td>
        <td>${customer.firstName} ${customer.lastName}</td>
        <td>${customer.address}</td>
        <td>${customer.email}</td>
        <td>
            <a href="#" onClick="onClickEdit(${customer.id})" class="btn btn-primary btn-circle btn-sm">
                <i class="fas fa-edit"></i>
            </a>
            <a href="#" onClick="onClickRemove(${customer.id})" class="btn btn-danger btn-circle btn-sm">
                <i class="fas fa-trash"></i>
            </a>
        </td>
    </tr>
    `
}

async function onClickRemove(id) {
    let res = confirm("Estas seguro de borrar este cliente?");
    if (!res) {
        return;
    }

    let url = URL_SERVER + 'customer/' + id;
    let config = {
        method: 'DELETE'
    };
    let response = await fetch(url, config);
    if (response.ok) {
        alert("Cliente borrado exitosamente");
        renderCustomers(await getCustomers());
    } else {
        alert("Error al borrar cliente");
    }
}
function onClickEdit(id){
    window.location.href= `modify-customer.html?id=${id}`;
}
function renderCustomers(customers) {
    console.log("customers: ", customers);
    let html = '';
    for (customer of customers) {
        let htmlRow = getHtmlRowCustomer(customer);
        html += htmlRow;
    }
    document.getElementById('customers-list').innerHTML = html;
}