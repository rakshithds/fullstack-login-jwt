window.onload = function() {
	const token = document.getElementById("access_token").value;
	const redirectUrl = document.getElementById("redirect_url").value;

	if (redirectUrl && redirectUrl != 'null') {
		window.location.href = redirectUrl + "?t-at=" + token;
	} else {
		window.location.href = '/home?t-at' + token;
	}
};