package br.com.fiap.main;

import br.com.fiap.beans.Remedio;
import br.com.fiap.dao.RemedioDAO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TesteSelecionarRemedio {

    public static void main(String[] args) throws SQLException, ClassNotFoundException {

        RemedioDAO remedioDAO = new RemedioDAO();

        List<Remedio> listaRemedios =  (ArrayList<Remedio>) remedioDAO.selecionar();

        if(listaRemedios != null){
            // foreach
            for(Remedio remedio : listaRemedios){
                System.out.println(
                        remedio.getCodigo() + " " +
                        remedio.getNome() + " " +
                        remedio.getPreco() + " " +
                        remedio.getDataDeFabricacao() + " " +
                        remedio.getDataDeValidade() + " \n"
                );
            }
        }
    }
}
