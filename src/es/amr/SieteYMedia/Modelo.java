package es.amr.SieteYMedia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.sound.sampled.AudioFileFormat;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class Modelo
{
	Random random = new Random();
		
	//Sonido
	File sf;
	AudioFileFormat aff;
	AudioInputStream ais;

	//BD Consultar Ranking BD
	public String obtenerRanking()
	{
		List<String[]> lista = new ArrayList<>();
		StringBuilder contenidoTextArea = new StringBuilder();
		try
		{
			FileReader fr = new FileReader("ranking.txt");
			BufferedReader entrada = new BufferedReader(fr);
			String linea;
			while ((linea = entrada.readLine()) != null)
			{
				String[] partes = linea.split(" -- ");
				if (partes.length == 2) {
	                String nombre = partes[0];
	                float puntos = Float.parseFloat(partes[1]);
	                lista.add(new String[]{nombre, String.valueOf(puntos)});
	            }
			}
			entrada.close();
			fr.close();
		} 
		catch (FileNotFoundException e)
		{
			System.out.println("Archivo NO encontrado");
		} 
		catch (IOException i)
		{
			System.out.println("Se produjo un error de Archivo");
		}
		lista.sort((a, b) -> Float.compare(Float.parseFloat(b[1]), Float.parseFloat(a[1])));
		for (int i = 0; i < Math.min(10, lista.size()); i++) 
		{
	        contenidoTextArea
	            .append(i + 1).append(". ")
	            .append(lista.get(i)[0]).append(" - ")
	            .append(lista.get(i)[1]).append("\n");
	    }
		return contenidoTextArea.toString();
	}
	
	//Guardar nombres de ganadores
	public void altaJugador(String nombre, String puntos)
	{
		try
		{
			FileWriter fw = new FileWriter("ranking.txt", true);
			BufferedWriter bw = new BufferedWriter(fw);
			PrintWriter salida = new PrintWriter(bw);
			salida.println(nombre + " -- " + puntos);
			salida.close();
			bw.close();
			fw.close();
		} 
		catch (IOException e)
		{
			System.out.println("Error en alta jugador");
		}
	}
		
	//Barajar cartas
	public String[] barajar(String[] cartas) 
	{
		for(int i = 0; i<cartas.length; i++) 
		{
			//Intercambio aleatorio de posiciones
			int mezcla = random.nextInt(cartas.length);
			String cambio = cartas[mezcla];
			cartas[mezcla] = cartas[i];
			cartas[i] = cambio;
		}
		return cartas;
	}
	
	//SONIDO al colocar carta en el tablero	
	public void SonidoCarta() 
	{
		File sf = new File("sonido\\Cartas.wav");
		try
		{
			aff = AudioSystem.getAudioFileFormat(sf);
			ais = AudioSystem.getAudioInputStream(sf);
			AudioFormat af = aff.getFormat();
			DataLine.Info info = new DataLine.Info(Clip.class, ais.getFormat(),
					((int) ais.getFrameLength() * af.getFrameSize()));
			Clip ol = (Clip) AudioSystem.getLine(info);
			ol.open(ais);
			ol.loop(Clip.LOOP_CONTINUOUSLY);
			Thread.sleep(150);
			ol.close();
		} catch (UnsupportedAudioFileException ee)
		{
			System.out.println(ee.getMessage());
		} catch (IOException ea)
		{
			System.out.println(ea.getMessage());
		} catch (LineUnavailableException LUE)
		{
			System.out.println(LUE.getMessage());
		} catch (InterruptedException e)
		{
			e.printStackTrace();
		}
	}
	
	//SONIDO Fin de Partida
	public void SonidoGanador() 
	{
		File sf = new File("sonido\\Ganar.wav");
		try
		{
			aff = AudioSystem.getAudioFileFormat(sf);
			ais = AudioSystem.getAudioInputStream(sf);
			AudioFormat af = aff.getFormat();
			DataLine.Info info = new DataLine.Info(Clip.class, ais.getFormat(),
					((int) ais.getFrameLength() * af.getFrameSize()));
			Clip ol = (Clip) AudioSystem.getLine(info);
			ol.open(ais);
			ol.loop(Clip.LOOP_CONTINUOUSLY);
			Thread.sleep(1245);
			ol.close();
		} catch (UnsupportedAudioFileException ee)
		{
			System.out.println(ee.getMessage());
		} catch (IOException ea)
		{
			System.out.println(ea.getMessage());
		} catch (LineUnavailableException LUE)
		{
			System.out.println(LUE.getMessage());
		} catch (InterruptedException e)
		{
			e.printStackTrace();
		}
	}
	
	//SONIDO Fin de Ronda
	public void SonidoRonda() 
	{
		File sf = new File("sonido\\Ronda.wav");
		try
		{
			aff = AudioSystem.getAudioFileFormat(sf);
			ais = AudioSystem.getAudioInputStream(sf);
			AudioFormat af = aff.getFormat();
			DataLine.Info info = new DataLine.Info(Clip.class, ais.getFormat(),
					((int) ais.getFrameLength() * af.getFrameSize()));
			Clip ol = (Clip) AudioSystem.getLine(info);
			ol.open(ais);
			ol.loop(Clip.LOOP_CONTINUOUSLY);
			Thread.sleep(700);
			ol.close();
		} catch (UnsupportedAudioFileException ee)
		{
			System.out.println(ee.getMessage());
		} catch (IOException ea)
		{
			System.out.println(ea.getMessage());
		} catch (LineUnavailableException LUE)
		{
			System.out.println(LUE.getMessage());
		} catch (InterruptedException e)
		{
			e.printStackTrace();
		}
	}
	
	//SONIDO Plantarse
	public void SonidoPlantarse() 
	{
		File sf = new File("sonido\\Plantarse.wav");
		try
		{
			aff = AudioSystem.getAudioFileFormat(sf);
			ais = AudioSystem.getAudioInputStream(sf);
			AudioFormat af = aff.getFormat();
			DataLine.Info info = new DataLine.Info(Clip.class, ais.getFormat(),
					((int) ais.getFrameLength() * af.getFrameSize()));
			Clip ol = (Clip) AudioSystem.getLine(info);
			ol.open(ais);
			ol.loop(Clip.LOOP_CONTINUOUSLY);
			Thread.sleep(660);
			ol.close();
		} catch (UnsupportedAudioFileException ee)
		{
			System.out.println(ee.getMessage());
		} catch (IOException ea)
		{
			System.out.println(ea.getMessage());
		} catch (LineUnavailableException LUE)
		{
			System.out.println(LUE.getMessage());
		} catch (InterruptedException e)
		{
			e.printStackTrace();
		}
	}
	
	//SONIDO Pasarse
	public void SonidoPasarse() 
	{
		File sf = new File("sonido\\Pasarse.wav");
		try
		{
			aff = AudioSystem.getAudioFileFormat(sf);
			ais = AudioSystem.getAudioInputStream(sf);
			AudioFormat af = aff.getFormat();
			DataLine.Info info = new DataLine.Info(Clip.class, ais.getFormat(),
					((int) ais.getFrameLength() * af.getFrameSize()));
			Clip ol = (Clip) AudioSystem.getLine(info);
			ol.open(ais);
			ol.loop(Clip.LOOP_CONTINUOUSLY);
			Thread.sleep(900);
			ol.close();
		} catch (UnsupportedAudioFileException ee)
		{
			System.out.println(ee.getMessage());
		} catch (IOException ea)
		{
			System.out.println(ea.getMessage());
		} catch (LineUnavailableException LUE)
		{
			System.out.println(LUE.getMessage());
		} catch (InterruptedException e)
		{
			e.printStackTrace();
		}
	}
	
	//WEB Manual de usuario
	public void webAyuda() 
	{
		String URL = "https://andy-mcfly.github.io/SieteYMedia-Ayuda.github.io/";
		
		if (java.awt.Desktop.isDesktopSupported())
		{
			java.awt.Desktop desktop = java.awt.Desktop.getDesktop();
			if (desktop.isSupported(java.awt.Desktop.Action.BROWSE))
			{
				try
				{
					java.net.URI uri = new java.net.URI(URL);
					desktop.browse(uri);
				} catch (URISyntaxException | IOException ex)
				{
					System.out.println(ex.getMessage());
				}
			}
		}
	}
}

