package org.sksm;

import edu.stanford.nlp.ling.CoreLabel;
import edu.stanford.nlp.pipeline.CoreDocument;
import edu.stanford.nlp.pipeline.StanfordCoreNLP;

import java.util.List;

public class LemmaExample {
    public static void main(String[] args) {
        StanfordCoreNLP stanfordCoreNLP = Pipeline.getPipeline();
        String text = "This is Saksham Prakash, I am extremely happiest";
        CoreDocument coreDocument = new CoreDocument(text);
        stanfordCoreNLP.annotate(coreDocument);
        List<CoreLabel> labels= coreDocument.tokens();
        for(CoreLabel label:labels){
            String lemma= label.lemma();
            System.out.println(label.originalText()+" = "+ lemma);

        }
    }
}
