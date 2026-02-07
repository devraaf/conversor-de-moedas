package devraaf.conversor.moedas.model;

import com.google.gson.annotations.SerializedName;

import java.util.Map;

public record FiltroMoedas(@SerializedName("base_code")
                            String baseCode,
                           @SerializedName("conversion_rates")
                            Map<String, Double> conversionRates,
                           String result
                           ) {

    public Map<String, Double> getConversionRates() {
        return conversionRates;
    }

}
