    $(document).ready(function() {
     function showMessage(message, type = 'success') {
        const messageBox = $('#message-box');
        messageBox.text(message);
        messageBox.removeClass('success error').addClass(type);
        messageBox.addClass('show');

        setTimeout(() => {
            messageBox.removeClass('show');
        }, 3000);
    }

     const urlParams = new URLSearchParams(window.location.search);
    const bookId = urlParams.get(id);

    if (!bookId) {
    showMessage('Error: Book ID is missing from the URL.', 'error');
    return;
}

    // Fetch book details from the server
    $.ajax({
    url: `/api/books/${bookId}`, //  API endpoint
    type: 'GET',
    success: function(response) {
    const book = response;
    $('#book-title').text(book.title);
    $('#book-author').text('Author: '+ book.author);
    $('#book-isbn').text('ISBN: ' + book.isbn);
    $('#book-description').text('Description: ' + book.description);
    $('#book-status').text('Status: ' + (book.available ? 'Available' : 'Unavailable'));

     if(book.coverUrl){
    $('#book-cover').attr('src', book.coverUrl);
}


     $('#borrow-button').click(function() {

    $.ajax({
    url: '/api/borrows/new',
    type: 'POST',
    contentType: 'application/json',
    data: JSON.stringify({ memberId: '123', bookId: bookId }),
    success: function(borrowResponse) {
    showMessage(borrowResponse.message);
    //update the book status on the page
    $('#book-status').text('Status: Unavailable');
    $('#borrow-button').prop('disabled', true);

},
    error: function(xhr, status, error) {
    showMessage('Error: ' + xhr.responseJSON.message, 'error');
}
});
});
},
    error: function(xhr, status, error) {
    showMessage('Error: ' + xhr.responseJSON.message, 'error');

}
});
});
