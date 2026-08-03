function trigger() {
     document
        .getElementById("hover")
        .addEventListener("mouseover", popup);
        }

function popup() {
     alert("Welcome to XYZ Bank!!!");
}

function hideInstructions() {
    document.getElementById("demo").style.display = "none";
}

function validateCustomer() {
    let custId = document.getElementById("custID").value;

    if (custId.includes("XYZ")) {

        document.getElementById("result").innerHTML =
            "Customer ID is valid. You can proceed further to generate coupon.";

    }

    else {

        document.getElementById("result").innerHTML =
            "You are not a valid customer.";

    }

}

function generateCoupon() {

    let custId = document.getElementById("custID").value;

    if (custId.includes("XYZ")) {

        let coupon = custId + "789456";

        document.getElementById("result").innerHTML =
            "Your Coupon is : " + coupon;

    }

    else {

        document.getElementById("result").innerHTML =
            "Invalid Customer ID. Coupon cannot be generated.";

    }

}