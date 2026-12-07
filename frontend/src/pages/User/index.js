import React, { useEffect, useState } from 'react';
import api from '../../services/api';
import Header from '../../components/Header';
import './style.css';

export default function User() {
  const [users, setUsers] = useState([]);
  const [loading, setLoading] = useState(true);
  const [message, setMessage] = useState(null);

  const [id, setId] = useState(null);
  const [name, setName] = useState('');
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');

  useEffect(() => {
    loadUsers();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, []);

  function apiErrorMessage(error, fallback) {
    return error.response?.data?.message || fallback;
  }

  async function loadUsers() {
    try {
      const response = await api.get('/v1/users');
      setUsers(response.data);
    } catch (error) {
      console.error(error);
      setMessage({ type: 'error', text: apiErrorMessage(error, 'Erro ao carregar usuários. O backend está rodando?') });
    } finally {
      setLoading(false);
    }
  }


  function resetForm() {
    setId(null);
    setName('');
    setEmail('');
    setPassword('');
  }


  async function save(event) {
    event.preventDefault();

    const payload = { id, name, email, password };

    try {
      if (id) {
        await api.put('/v1/users', payload);
        setMessage({ type: 'success', text: `Usuário "${name}" atualizado com sucesso.` });
      } else {
        await api.post('/v1/users', payload);
        setMessage({ type: 'success', text: `Usuário "${name}" cadastrado com sucesso.` });
      }

      await loadUsers();
      resetForm();
    } catch (error) {
      console.error(error);
      setMessage({ type: 'error', text: apiErrorMessage(error, 'Erro ao salvar usuário.') });
    }
  }


  async function deleteUser(id) {
    if (!window.confirm('Tem certeza que deseja excluir?')) return;

    try {
      await api.delete(`/v1/users/${id}`);
      setUsers((old) => old.filter((user) => user.id !== id));
      setMessage({ type: 'success', text: 'Usuário excluído com sucesso.' });
    } catch (error) {
      console.error(error);
      setMessage({ type: 'error', text: apiErrorMessage(error, 'Erro ao excluir usuário.') });
    }
  }


  function updateUser(user) {
    setId(user.id);
    setName(user.name);
    setEmail(user.email || '');
    setPassword('');
  }


  return (
    <>
      <Header title="TEPW - CRUD de Usuários" />
      <div className="app-container">
        {message && (
          <div className={`message message-${message.type}`}>
            {message.text}
            <button type="button" onClick={() => setMessage(null)}>×</button>
          </div>
        )}

        <div className="user-layout">
          <form className="card user-form" onSubmit={save}>
            <h2>{id != null ? `Editar usuário #${id}` : 'Novo usuário'}</h2>

            <div className="user-form-fields">
              <input name="name" value={name} onChange={(e) => setName(e.target.value)} placeholder="Nome Completo" required />
              <input name="email" value={email} onChange={(e) => setEmail(e.target.value)} placeholder="E-mail" type="email" required />
              <input name="password" value={password} onChange={(e) => setPassword(e.target.value)} placeholder="Senha" type="password" required />
            </div>

            <div className="user-form-actions">
              <button className="button" type="submit">
                {id != null ? 'Atualizar' : 'Salvar'}
              </button>
              {id != null && (
                <button className="button button-secondary" type="button" onClick={resetForm}>
                  Cancelar
                </button>
              )}
            </div>
          </form>

          <div className="card user-list">
            <div className="user-list-header">
              <h2>Usuários cadastrados</h2>
              <span className="badge">{users.length}</span>
            </div>

            {loading ? (
              <p className="user-list-empty">Carregando...</p>
            ) : users.length === 0 ? (
              <p className="user-list-empty">Nenhum usuário cadastrado. Use o formulário ao lado.</p>
            ) : (
              <table className="user-table">
                <thead>
                  <tr>
                    <th>ID</th>
                    <th>Nome</th>
                    <th>Ações</th>
                  </tr>
                </thead>
                <tbody>
                  {users.map((user) => (
                    <tr key={user.id} className={user.id === id ? 'editing' : ''}>
                      <td>{user.id}</td>
                      <td>{user.name}</td>
                      <td className="user-actions-cell">
                        <button type="button" className="action-button" onClick={() => updateUser(user)}>Editar</button>
                        <button type="button" className="action-button action-button-danger" onClick={() => deleteUser(user.id)}>Excluir</button>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            )}
          </div>
        </div>
      </div>
    </>
  );
}


