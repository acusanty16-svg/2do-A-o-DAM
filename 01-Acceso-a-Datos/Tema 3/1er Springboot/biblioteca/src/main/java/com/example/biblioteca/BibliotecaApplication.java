package com.example.biblioteca;

import com.example.biblioteca.model.Autor;
import com.example.biblioteca.model.Libro;
import com.example.biblioteca.repository.AutorRepository;
import com.example.biblioteca.repository.LibroRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class BibliotecaApplication {

    public static void main(String[] args) {
		SpringApplication.run(BibliotecaApplication.class, args);
	}
	@Bean
	CommandLineRunner demostrarFuncionesJpa (AutorRepository autorRepository, LibroRepository libroRepository) {
		return args -> {

			if (libroRepository.count() > 0){
				libroRepository.deleteAllInBatch();
			}
			if(autorRepository.count() > 0){
				autorRepository.deleteAllInBatch();
			}


			//SAVE
			Autor borges = new Autor("Jorge Luis Borges","Argentina");
			System.out.println("ID: "+borges.getId());
			autorRepository.save(borges);
			System.out.println("ID despues de grabar memoria: "+borges.getId());

			Autor allende = autorRepository.save(new Autor("Isabel Allende","Chile"));
			Autor cervantes = autorRepository.save(new Autor("Miguel de Cervantes","España"));
			Autor vargas = new Autor("Mario Vargas Llosa","Peru");
			Autor gabo = new Autor("Gabriel Garcia Marquez", "Colombia");


			List<Autor> autoresGuardados = autorRepository.saveAll(List.of(gabo,vargas));

			Libro cien = new Libro("Cien años de soledad","Novela",1967,25.5,true);
			Libro amor = new Libro("El amor en los tiempos de colera",
					"Novela",1985,17,false);

			amor.setAutor(gabo);
			cien.setAutor(gabo);

           List<Libro> librosGuardados = new ArrayList<>();
			librosGuardados.add(cien);
			librosGuardados.add(amor);
			libroRepository.saveAll(librosGuardados);


			gabo.getLibros().add(cien);
			gabo.getLibros().add(amor);

			for(Autor autor: autoresGuardados){
				if (!autor.getLibros().isEmpty()){
					System.out.println(autor.getNombre()+" tiene estos libros escritos: "+ autor.getLibros());
				}else{
					System.out.println(autor.getNombre() + " No tiene libros escritos aun, sorry");
				}

			}

			//FIND
			var buscaId= cien.getId();
			Optional<Libro> resultado = libroRepository.findById(buscaId);
			resultado.ifPresentOrElse(
					libro -> System.out.println("Libro encontrado. Autor: "+libro.getTitulo()),
					() -> System.out.println("No existe libro con ID: "+buscaId)
			);
			var buscaId2=100;
			Optional<Libro> resultado2 = libroRepository.findById(buscaId2);
			resultado2.ifPresentOrElse(
					libro -> System.out.println("Libro encontrado. Autor: "+libro.getTitulo()),
					() -> System.out.println("No existe libro con ID: "+buscaId2)
			);
			List<Libro> listaLibros = libroRepository.findAll();
			for(Libro libros: listaLibros){
				System.out.println("ID: "+libros.getId() + "; Titulo: "+libros.getTitulo() +
						"; Autor: "+libros.getAutor().getNombre());
			}
			String inicioTitulo = "el";
			List<Libro> librosEncontrados = libroRepository.findAll()
					.stream().filter(l -> l.getTitulo().toLowerCase()
							.startsWith(inicioTitulo.toLowerCase())).toList();

			if (librosEncontrados.isEmpty()){
				System.out.println("No existe coincidencia");
			}else{
				System.out.println("Titulos que empiezan por el valor: "+inicioTitulo);
				for(Libro libros: librosEncontrados){
					System.out.println("ID: "+libros.getId() + "; Titulo: "+libros.getTitulo() +
							"; Autor: "+libros.getAutor().getNombre());
					System.out.println();
				}
			}
			List<String> paises = new ArrayList();
			paises.add("Colombia");
			paises.add("Chile");
			paises.add("Argentina");
			int precioMax = 20;

			libroRepository.buscarPorPaisesYPrecioMaximo(paises,precioMax)
					.forEach(libro ->
							System.out.println("Titulo: "+libro.getTitulo() + "\nPrecio: "+libro.getPrecio()));

		};
	}

}

