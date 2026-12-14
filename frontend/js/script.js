function searchBooks() {

    let searchInput =
        document.getElementById("searchInput").value.toLowerCase();

    let books =
        document.querySelectorAll(".book-card");

    books.forEach(function(book) {

        let bookName =
            book.querySelector("h3").innerText.toLowerCase();

        if (bookName.includes(searchInput)) {

            book.style.display = "block";

        } else {

            book.style.display = "none";

        }

    });

}
function filterBooks(category) {

    let books = document.querySelectorAll(".book-card");

    books.forEach(function(book) {

        let bookCategory =
            book.getAttribute("data-category");

        if (
            category === "all" ||
            bookCategory === category
        ) {

            book.style.display = "block";

        } else {

            book.style.display = "none";

        }

    });

}
function readFreeBook() {

    window.location.href = "read-book.html";

}


function buyBook() {

    alert("This is a paid book. Please login and purchase the book.");

    window.location.href = "login.html";

}