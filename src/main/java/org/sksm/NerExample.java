package org.sksm;

import edu.stanford.nlp.ling.CoreAnnotations;
import edu.stanford.nlp.ling.CoreLabel;
import edu.stanford.nlp.pipeline.CoreDocument;
import edu.stanford.nlp.pipeline.StanfordCoreNLP;

import java.util.List;

public class NerExample {
    public static void main(String[] args) {
        StanfordCoreNLP stanfordCoreNLP = Pipeline.getPipeline();
        String text = "This is Saksham Prakash, I live in Patna";
        CoreDocument coreDocument = new CoreDocument(text);
        stanfordCoreNLP.annotate(coreDocument);
        List<CoreLabel> labels= coreDocument.tokens();
        for(CoreLabel label:labels){
            String ner= label.get(CoreAnnotations.NamedEntityTagAnnotation.class);
            System.out.println(label+" = "+ ner);
        }


    }
}
