//package ServletFilters.WEB-INF.src;

import java.io.IOException;

//import javax.servlet.Filter;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class FiltroCronometro implements Filter {
    private static final Log log = LogFactory.getLog(FiltroCronometro.class);

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        log.info("Inicializando el filtro Cronometro");
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        long startTime = System.currentTimeMillis();
        log.info("Iniciando procesamiento del filtro Cronómetro");
        // Que el filtro continúe con la cadena de filtros y el procesamiento del
        // servlet
        // (el pedido siga su camino)
        chain.doFilter(request, response);
        long endTime = System.currentTimeMillis();
        // Registramos el tiempo transcurrido en el procesamiento del filtro
        log.debug("Finalizando procesamiento del filtro Cronómetro. Tiempo transcurrido: " + (endTime - startTime)
                + " ms");
    }

    @Override
    public void destroy() {
        log.info("Destruyendo el filtro Cronometro");
    }
}
