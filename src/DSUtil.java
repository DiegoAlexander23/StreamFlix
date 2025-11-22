import java.io.File;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import weka.core.Attribute;
import weka.core.DenseInstance;
import weka.core.Instance;
import weka.core.Instances;
import weka.core.converters.ArffSaver;

public class DSUtil {
    void GenerarDataset() throws SQLException, IOException {
        ResultSet rs = new DAO().ObtenerDatos();

        ArrayList<Attribute> atributos = new ArrayList<Attribute>();

        
        ArrayList<String> categorias = new ArrayList<>();
        categorias.add("Accion");
        categorias.add("Comedia");
        categorias.add("Drama");
        categorias.add("Terror");
        categorias.add("Ciencia Ficcion");
        categorias.add("Romance");
        categorias.add("Suspenso");
        categorias.add("Animacion");
        categorias.add("Documental");
        categorias.add("Fantasia");
        atributos.add(new Attribute("categoria", categorias));

        ArrayList<String> paises = new ArrayList<String>();
        paises.add("USA");
        paises.add("MEX");
        paises.add("PE");
        atributos.add(new Attribute("pais", paises));


        ArrayList<String> valoresGusto = new ArrayList<String>();
        valoresGusto.add("Si");
        valoresGusto.add("No");
        atributos.add(new Attribute("gusto", valoresGusto));

        Instances data = new Instances("PeliculasDataset", atributos, 0);

        data.setClassIndex(data.numAttributes() - 1);

        while (rs.next()) {
            Instance instance = new DenseInstance(data.numAttributes());
            instance.setValue(atributos.get(0), rs.getString("categoria"));
            instance.setValue(atributos.get(1), rs.getString("pais"));
            instance.setValue(atributos.get(2), rs.getString("gusto"));

            instance.setDataset(data);
            data.add(instance);
        }

        ArffSaver arff = new ArffSaver();
        arff.setInstances(data);
        arff.setFile(new File("peliculas_dataset.arff"));
        arff.writeBatch();
        
        System.out.println("Dataset ARFF generado correctamente!");
    }
}
