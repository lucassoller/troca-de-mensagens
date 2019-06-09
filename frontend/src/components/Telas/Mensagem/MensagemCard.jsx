import React from 'react'
import Button from '../../generic/Button/Button'
import '../../Reserva/MinhasReservasCard/MinhasReservasCard'
import FormatarData from '../../../FormatarData'
export default class MensagemCardCard extends React.Component{

    render() {
        return (
            <div className="MinhaReserva">
                <div className="MinhaReservaCard">
                    <div className="foto">
                        <h2>{this.props.usuario.substring(0,1)}</h2>
                    </div>
                    <div className="content">
                        <div className="header">
                            <div className="usuario">{this.props.usuario}</div>
                            <div className="data">{FormatarData.formatar(this.props.dataDeEnvio)}</div>
                        </div>
                        <div className="conteudo">{this.props.conteudo}</div>
                    </div>        
                </div>
            </div>)
    }
}