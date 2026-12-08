class jugador
 attr_accessor :nombre, :puntos, :vidas

  def initialize(nombre)
    @nombre nombre
    @puntos = 0
    @vidas = 3
  end
end

class MonedaMutante
    def recolectar(jugador)
     jugador.puntos += 100
    puts "marcador #(jugador.puntos)"

    puts "'ding.mp3'"
 end
end

class GoomaMutante
    def atacar(jugador)
        jugador.vidas -= 1
        puts "daño recibido: 1. vidas restantes: #{jugador.vidas}"
        puts "'ouch.mp3'"

        if jugador.vidas <= 0
            puts "'game_over.mp3'"
            puts "game over. mario fue aplastado"
        end
    end
end

mario = Jugadorugador.new("mario")
moneda = MonedaMutante.new
goomba = GoomaMutante.new

puts "-- iniciando nivel 1-1 ---"
puts "Mario  tiene #{mario.vidas} vidas"
moneda.recolectar(mario)

print "¿cuantos goombas emboscan a mario de golpe?: "
cantidad_goombas = gets.chomp.to_i

cantidad_goombas.times daño
  goomba.atacar(mario)
end
