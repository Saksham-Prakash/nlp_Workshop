package org.sksm;

import edu.stanford.nlp.ling.CoreAnnotations;
import edu.stanford.nlp.ling.CoreLabel;
import edu.stanford.nlp.pipeline.CoreDocument;
import edu.stanford.nlp.pipeline.StanfordCoreNLP;

import java.util.List;

public class PosExample {
    public static void main(String[] args) {
        StanfordCoreNLP stanfordCoreNLP = Pipeline.getPipeline();
        String text = "This is Saksham Prakash, I am very happy";
        CoreDocument coreDocument= new CoreDocument(text);
        stanfordCoreNLP.annotate(coreDocument);
        List<CoreLabel> labels= coreDocument.tokens();
        for(CoreLabel label:labels){
            String pos=label.get(CoreAnnotations.PartOfSpeechAnnotation.class);
            System.out.println(label+" = "+ pos);
        }

    }
}
