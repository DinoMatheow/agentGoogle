package com.assints.agent.service;

import java.util.List;
import java.util.Map;

import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import com.assints.agent.config.ClientResolver;
import com.assints.agent.dto.analysis.AccidentAnalysis;
import com.assints.agent.dto.analysis.RouteSummary;

import org.springframework.core.io.Resource;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j  
@RequiredArgsConstructor
public class AnalysisServiceImple implements AnalysisServices {

  private final ClientResolver clientResolver;

  @Value("classpath:prompts/structured-analysis.st")  
  private Resource accidentAnalysisPrompt;

  private PromptTemplate accidentAnalysisTemplate;

  @PostConstruct
  void init() {
    accidentAnalysisTemplate = new PromptTemplate(accidentAnalysisPrompt);
  }
  

@Override
public RouteSummary summarizeRoute(String route, String model) {

    var converter = new BeanOutputConverter<>(RouteSummary.class);

    
    return clientResolver.resolveClient(model)
          .prompt()
          .user("proporciona un resumen de la siguiente ruta:  " + route)
          .call()
          .entity(RouteSummary.class);

    // String format = converter.getFormat();

//     String prompt = """
//             Eres un asistente especializado en transporte
//             terrestre interprovincial en Perú.

//             Analiza la siguiente consulta:
//             %s

//             Identifica únicamente:
//             - Ciudad de origen.
//             - Ciudad de destino.

//             No inventes información.
//             Si falta un dato, utiliza null.

//             Devuelve la respuesta siguiendo este formato:
//             %s
//             """.formatted(route, format);

//     log.info("Analizando ruta con modelo: {}", model);

//     String jsonResponse = resolveClient(model)
//             .prompt(prompt)
//             .call()
//             .content();

//     log.info("Respuesta del modelo: {}", jsonResponse);

//     return converter.convert(jsonResponse);
 }

@Override
public List<RouteSummary> listRelateCondition(List<String> routes, String model) {
  log.info("List of conditions and relationships - model: {} " , model);
  return clientResolver.resolveClient(model)
          .prompt()
          .user("Proporciona un resumen de las siguientes rutas: " + routes)
          .call()
          .entity(new ParameterizedTypeReference<>() {});
}

@Override
public AccidentAnalysis analyzeAccident(String accident, String model) {

    log.info("Analyze Accident - accident: {}, model: {}", accident, model);

    String message = accidentAnalysisTemplate.render(
        Map.of("incident", accident)
    );

    return clientResolver.resolveClient(model)
            .prompt()
            .user(message)
            .call()
            .entity(AccidentAnalysis.class);
}


   
    
}
