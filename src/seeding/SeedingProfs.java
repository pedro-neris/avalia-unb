/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package seeding;

import Connection.ConnectionFactory;
import classes.Aluno;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import model.dao.AlunoDAO;
import model.dao.ProfessorDAO;

/**
 *
 * @author pedro
 */
public class SeedingProfs implements SeedingControl {

    @Override
    public boolean tableIsEmpty() {
        Connection con = ConnectionFactory.getDatabaseConnection(); //abrindo conexao
        PreparedStatement stmt = null;  //preparando a sql para execucao
        ResultSet rs = null;
        boolean tabelaVazia = true;
        try {
            stmt = con.prepareStatement("SELECT * FROM professores");
            rs = stmt.executeQuery();           
            while(rs.next()){
                tabelaVazia = false;
                break;
            }           
        } catch (SQLException ex) {
            Logger.getLogger(ProfessorDAO.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            ConnectionFactory.closeConnection(con, stmt, rs);
        }
        return tabelaVazia;

    }

    @Override
    public void seeding() {
         //evita que sejam feitos varios seedings, duplicando dados
        if (this.tableIsEmpty()){
            Connection con = null;
        Statement stmt = null;
            try {
                con = ConnectionFactory.getInitialConnection();
                stmt = con.createStatement();         
                stmt.close();
                ConnectionFactory.closeConnection(con);
                con = ConnectionFactory.getDatabaseConnection();
                stmt = con.createStatement();
                String useDatabaseSQL = "USE avaliaunb;";
                stmt.executeUpdate(useDatabaseSQL);
                //populando o banco de dados com professores
                String seedingProfessores= """
                INSERT INTO professores (nome, email, departamento, listaDisciplinas,  listaHorarios)
                                            VALUES ("Walter White", "walter.white@unb.br", "Departamento de Engenharia Elétrica", "ELE0203,ELE0345", "ELE0203:23M34;ELE0345:46N12"),
                                            ("Hermione Granger", "hermione.granger@unb.br", "Departamento de Engenharia Elétrica", "ELE0110,ELE0345", "ELE0110:35T12;ELE0345:45M45"),
                                            ("Sheldon Cooper", "sheldon.cooper@unb.br", "Departamento de Matemática", "MAT0451,MAT0308", "MAT0451:24N12;MAT0308:35M34"),
                                            ("Tony Stark", "tony.stark@unb.br", "Departamento de Física", "FIS0205,FIS0370", "FIS0205:35M12;FIS0370:56N34"),
                                            ("Ellen Ripley", "ellen.ripley@unb.br", "Departamento de Física", "FIS0102,FIS0205", "FIS0102:24T34;FIS0205:45M45"),
                                            ("Neo Anderson", "neo.anderson@unb.br", "Departamento de Ciência da Computação", "CIC0101,CIC0202", "CIC0101:24T12;CIC0202:46M34"),
                                            ("Ada Lovelace", "ada.lovelace@unb.br", "Departamento de Ciência da Computação", "CIC0303,CIC0404", "CIC0303:35N12;CIC0404:56T45"),
                                            ("Elliot Alderson", "elliot.alderson@unb.br", "Departamento de Ciência da Computação", "CIC0505,CIC0606", "CIC0505:24M12;CIC0606:46N34"),
                                            ("Charles Xavier", "charles.xavier@unb.br", "Departamento de Biologia", "BIO0101,BIO0202", "BIO0101:24T12;BIO0202:46T34"),
                                            ("Dana Scully", "dana.scully@unb.br", "Departamento de Biologia", "BIO0303,BIO0404", "BIO0303:35N12;BIO0404:56M45"),
                                            ("Bruce Banner", "bruce.banner@unb.br", "Departamento de Biologia", "BIO0505,BIO0606", "BIO0505:24N12;BIO0606:24N34"),
                                            ("Jesse Pinkman", "jesse.pinkman@unb.br", "Departamento de Química", "QUI0303,QUI0404", "QUI0303:34M45;QUI0404:56M45"),
                                            ("Marie Curie", "marie.curie@unb.br", "Departamento de Química", "QUI0505,QUI0606", "QUI0505:24T12;QUI0606:46N34"),
                                            ("Sócrates", "socrates@unb.br", "Departamento de Filosofia", "FIL0101,FIL0202", "FIL0101:24M12;FIL0202:46T34"),
                                            ("Tyrion Lannister", "tyrion.lannister@unb.br", "Departamento de Filosofia", "FIL0303,FIL0404", "FIL0303:35T12;FIL0404:45M45"),
                                            ("Morpheus", "morpheus@unb.br", "Departamento de Filosofia", "FIL0505,FIL0606", "FIL0505:24T12;FIL0606:24T34"),
                                            ("Indiana Jones", "indiana.jones@unb.br", "Departamento de História", "HIS0101,HIS0202", "HIS0101:24M12;HIS0202:24T34"),
                                            ("Daenerys Targaryen", "daenerys.targaryen@unb.br", "Departamento de História", "HIS0303,HIS0404,HIS0505", "HIS0303:35N12;HIS0404:35M45;HIS0505:24T23"),
                                            ("Lara Croft", "lara.croft@unb.br", "Departamento de História", "HIS0505,HIS0606", "HIS0505:24T12;HIS0606:46N34"),
                                            ("William Shakespeare", "william.shakespeare@unb.br", "Departamento de Letras", "LET0202,LET0404", "LET0202:46T34;LET0404:24M34"),
                                            ("Lisbeth Salander", "lisbeth.salander@unb.br", "Departamento de Letras", "LET0303,LET0404", "LET0303:36N12;LET0404:56M45"),
                                            ("Atticus Finch", "atticus.finch@unb.br", "Departamento de Letras", "LET0505,LET0606", "LET0505:24T12;LET0606:24T34"),
                                            ("Edmond Dantès", "edmond.dantes@unb.br", "Departamento de Letras", "LET0707,LET0808", "LET0707:26M12;LET0808:46M34"),
                                            ("Conde Drácula", "conde.dracula@unb.br", "Departamento de Letras", "LET0909,LET1010", "LET0909:34N12;LET1010:45M45;LET1414:56N12"),
                                            ("Elizabeth Bennet", "elizabeth.bennet@unb.br", "Departamento de Letras", "LET1111,LET1212", "LET1111:24N12;LET1212:24N34"),
                                            ("Sherlock Holmes", "sherlock.holmes@unb.br", "Departamento de Letras", "LET1313,LET1414", "LET1313:35M12;LET1414:35M34"),
                                            ("Raven Roth", "raven.roth@unb.br", "Departamento de Psicologia", "PSI0101,PSI0202", "PSI0101:23M12;PSI0202:24T34"),
                                            ("Carly Shay", "carly.shay@unb.br", "Departamento de Psicologia", "PSI0303,PSI0404", "PSI0303:35T12;PSI0404:35M45"),
                                            ("Finn Mertens", "finn.mertens@unb.br", "Departamento de Psicologia", "PSI0505,PSI0606", "PSI0505:25T12;PSI0606:45N34"),
                                            ("Robin", "robin.titans@unb.br", "Departamento de Artes", "ART0101,ART0202", "ART0101:25M12;ART0202:45T34"),
                                            ("Starfire", "starfire@unb.br", "Departamento de Artes", "ART0303,ART0404", "ART0303:36N12;ART0404:35M45"),
                                            ("Cyborg", "cyborg@unb.br", "Departamento de Educação Física", "EDF0101,EDF0202,EDF0303", "EDF0101:26M12;EDF0202:46T34;EDF0303:45T23"),
                                            ("Sam Puckett", "sam.puckett@unb.br", "Departamento de Educação Física", "EDF0303,EDF0404", "EDF0303:23N12;EDF0404:56M45"),
                                            ("Marceline", "marceline@unb.br", "Departamento de Educação Física", "EDF0505,EDF0606", "EDF0505:25T12;EDF0606:24N34"),
                                            ("Freddie Benson", "freddie.benson@unb.br", "Departamento de Música", "MUS0101,MUS0202", "MUS0101:25M12;MUS0202:24T34"),
                                            ("Mutano", "beast.boy@unb.br", "Departamento de Música", "MUS0505,MUS0606", "MUS0505:24T12;MUS0606:46N34")
                                                 """;
                stmt.executeUpdate(seedingProfessores);
                
            }
            catch(SQLException ex){
                Logger.getLogger(AlunoDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, "Erro ao atualizar!" + ex);
            }finally{
                if (stmt != null) {
                    try {
                        stmt.close();
                    } catch (SQLException ex) {
                        Logger.getLogger(AlunoDAO.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
                ConnectionFactory.closeConnection(con);
            }  

            
        }
    }

}
