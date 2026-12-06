package com.rag.documentation_rag.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChunkingService{
    private static final int chunk_size=1000;
    private static final int overlap = 200;

    public List<String> getChunks(String text){
        List<String>chunks = new ArrayList<>();

        int index = 0;

        while(index<text.length()){
            String chunk;
            if(index+chunk_size>=text.length()){
                chunk = text.substring(index);
                chunks.add(chunk);
                break;
            }else{
                chunk = text.substring(index,index+chunk_size);
            }
            index+=(chunk_size-overlap);
            chunks.add(chunk);
        }

        return chunks;
    }
}
