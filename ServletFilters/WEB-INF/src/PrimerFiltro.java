//package ServletFilters.WEB-INF.src;

import java.io.IOException;

//import javax.servlet.Filter;
import jakarta.servlet.Filter;

//import javax.servlet.FilterChain;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

public class PrimerFiltro implements Filter {

    @Override
    public void init(FilterConfig fc) throws ServletException {
        // Código de inicialización del filtro
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        // Código de filtrado antes de acceder al recurso solicitado

        // Invocamos al resto de los filtros y últimamente al recurso solicitado
        chain.doFilter(req, res);

        // Código de filtrado después de acceder al recurso solicitado
    }

    @Override
    public void destroy() {
        // Código de destrucción del filtro aquí
    }

}
