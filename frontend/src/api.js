const base=import.meta.env.VITE_API_URL||'http://localhost:8080/api';
export async function api(path,options={}){const token=localStorage.getItem('token');const response=await fetch(base+path,{...options,headers:{'Content-Type':'application/json',...(token?{Authorization:`Bearer ${token}`}:{ }),...options.headers}});if(response.status===204)return null;const data=await response.json().catch(()=>({mensagem:'Resposta inválida do servidor'}));if(!response.ok)throw new Error(data.mensagem||'Não foi possível concluir a operação');return data;}

