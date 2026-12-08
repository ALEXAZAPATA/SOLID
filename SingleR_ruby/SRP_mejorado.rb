class jugador
 attr_accessor :nombre, :puntos, :vidas
 
  def initialize(nombre)
    @nombre nombre
    @puntos = 0
    @vidas = 3
  end
end

class Moneda  
    def valor_puntos; 100; end
end

class Goomba
    def dano_ataque; 1; end 
end 

class SistemaDeAudio
    def reproducir(evento)
        sonidos ={
            moneda:"'ding.mp3'"
            dano:"'ouch.mp3'"
            game_over:"'game_over.mp3'"
        }
        puts sonidos{evento}
    end
end

class SistemaDePoderes
    def consumir_hongo(jugador)
        jugador.estado = :grande
        puts "[PODER] omaigad!!!!!, mario comio el hongo y ahora es grande"
    end 
end 

class SsistemaDePuntuacion
    def sumar_puntos(jugador, cantidad)
        jugador.puntos +=cantidad
        puts "[{+#{cantidad}pts, Marcador: #{jugador.puntos}}]"
        end
    end

class SistemaDeSalud
    def recibido_dano(jugador, cantidad)
        return if cantidad <= 0
        if jugador.estado == :grande
            jugador.estado == :pequeno
            cantidad -= 1
            puts"[ESTADO] el golpe le quito poder a mario"
        end 

        jugador.vidas -= cantidad
        jugador.vidas = 0 if jugador.vidas < 0

puts "daño recibido:  #{cantidad}. vidas restantes: #{jugador.vidas}"
    end
end

mario = jugador.new("Mario")
audio = SistemaDeAudio.new
marcador = SsistemaDePuntuacion.new
salud = SistemaDeSalud.new
moneda = Moneda.new
goomba = Goomba.new
poderes = SistemaDePoderes.new
hongo = Hongo.new 
bowser = Bowser.new




puts "---INICIA NIVEL 1---"
marcador.sumar_puntos(mario, moneda.valor_puntos)
audio.reproducir(:moneda)

print"cuantos goomba balean a mario de golpe?: "
cantidad_goombas = gets.chomp.to_i

if cantidad_goombas < 0
    puts "goombas negativos? mejor digamos q lo ataacaron 0 goombas "
        cantidad_goombas = 0
end

puts "¡#{cantidad_goombas} goombas atacan al mismo tiempo"
dano_total = goomba.dano_ataque * cantidad_goombas

if cantidad_goombas > 0 
    if mario.vidas <= 0
        audio.reproducir(:dano)
      salud.recibido_dano(mario,dano_total)
    end 

    puts"--- resultado final---"
    if maario.vida <= 0
        audio.reproducir(:game_over)
        puts "gg. game over. mario fue aplastado"
    else
        puts"mario sobrevivio"
    end 

