window.onload = function(){
	const params = new Proxy(new URLSearchParams(window.location.search), {
		get: (searchParams, prop) => searchParams.get(prop),
	});
	let redirectUrl = params.redirect_url;
	
	var hiddenField = document.createElement("input");
	hiddenField.setAttribute("type", "hidden");
	hiddenField.setAttribute("value", redirectUrl);
	hiddenField.setAttribute("name", "redirectUrl");
	
	document.getElementById("loginForm").appendChild(hiddenField);
}