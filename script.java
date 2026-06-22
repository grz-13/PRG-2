let data=[];

function hitung(){

let uangSaku=

parseInt(document.getElementById("uangSaku").value);

let pengeluaran=

parseInt(document.getElementById("pengeluaran").value);

let target=

parseInt(document.getElementById("target").value);

if(

isNaN(uangSaku)

||

isNaN(pengeluaran)

||

isNaN(target)

){

alert("Isi semua data");

return;

}

let tabungan=

uangSaku-pengeluaran;

let progress=

(tabungan/target)*100;

if(progress>100){

progress=100;

}

document.getElementById("hasil")

.innerHTML=`

<p>💵 Uang Saku : Rp${uangSaku}</p>

<p>💸 Pengeluaran : Rp${pengeluaran}</p>

<p>💰 Tabungan : Rp${tabungan}</p>

<p>🎯 Progress : ${progress.toFixed(1)}%</p>

`;

data.push({

tanggal:new Date().toLocaleString(),

uangSaku,

pengeluaran,

tabungan

});

render();

}

function render(){

let tabel=

document.getElementById("tabel");

tabel.innerHTML="";

for(let i=0;i<data.length;i++){

tabel.innerHTML+=`

<tr>

<td>${data[i].tanggal}</td>

<td>Rp${data[i].uangSaku}</td>

<td>Rp${data[i].pengeluaran}</td>

<td>Rp${data[i].tabungan}</td>

</tr>

`;

}

}