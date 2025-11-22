import weka.classifiers.Classifier;
import weka.classifiers.trees.J48;
import weka.core.DenseInstance;
import weka.core.Instance;
import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;

public class Arbol {
    public static void main(String[] args) throws Exception {
        new DSUtil().GenerarDataset();

        Instances data = DataSource.read("peliculas_dataset.arff");
        data.setClassIndex(data.numAttributes() - 1);

        Classifier modelo = new J48();
        modelo.buildClassifier(data);

        Instance prueba = new DenseInstance(data.numAttributes());
        prueba.setValue(data.attribute("categoria"), "Comedia");
        prueba.setValue(data.attribute("pais"), "USA");//PARA PROVAR: USA PE MEX
        prueba.setDataset(data);

        double idx = modelo.classifyInstance(prueba);
        String recomendacion = data.classAttribute().value((int) idx);
        System.out.println("Recomendación: " + recomendacion);

    }
}
