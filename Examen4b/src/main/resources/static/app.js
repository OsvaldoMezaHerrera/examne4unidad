async function createReport(){
    const productName = document.getElementById("productName");
    const problemDescription = document.getElemntById("problemDescription");
    const reportDate = document.getElementById("reportDate");
    let msg = document.getElementById("msg");

    msg.innerHTML = ""

    const response = await fetch("/report",{
        method:"POST",
        body: JSON.stringfy({
            productName,
            problemDescription,
           reportDate
        })
    });

    if(!response.ok){
        msg.innerHTML= "<span class='error'> Error</span>";
    }
    else{
        msg.innerHTML= "<span class='success'> guardado correctamente </span>"
    }
}