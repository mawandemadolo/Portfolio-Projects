# This code is the same as we had last week.
from random import randrange

class Pet():
    boredom_decrement = 4
    hunger_decrement = 6
    boredom_threshold = 5
    hunger_threshold = 10
    sounds = ['Woof']
    def __init__(self, name = "Kitty"):
        self.name = name
        self.hunger = randrange(self.hunger_threshold)
        self.boredom = randrange(self.boredom_threshold)
        self.sounds = self.sounds[:]

    def clock_tick(self):
        self.boredom += 1
        self.hunger += 1

    def mood(self):
        if self.hunger <= self.hunger_threshold and \
           self.boredom <= self.boredom_threshold:
            return "happy"
        elif self.hunger > self.hunger_threshold:
            return "hungry"
        else:
            return "bored"

    def __str__(self):
        state = "\tI'm {} the {}. I feel {}.".format(self.name, type(self).__name__, self.mood())
        return state

    def hi(self):
        random_sound = self.sounds[randrange(len(self.sounds))]
        print('\t\t{} says {}'.format(self.name,
                                      random_sound))
        self.reduce_boredom()

    def teach(self, word):
        self.sounds.append(word)
        self.reduce_boredom()

    def feed(self):
        self.reduce_hunger()

    def reduce_hunger(self):
        self.hunger = max(0, self.hunger - self.hunger_decrement)

    def reduce_boredom(self):
        self.boredom = max(0, self.boredom - self.boredom_decrement)

# This code defines a Cat class that inherits from Pet
# and overrides the mood method to return more emotional
# states including "grumpy; leave me alone" and "randomly
# annoyed" based on hunger, boredom levels, and random chance.
class Cat(Pet):
    sounds = ['Meow']
    def mood(self):
        if self.hunger > self.hunger_threshold:
            return "hungry"
        if self.boredom < 2:
            return "grumpy; leave me alone"
        elif self.boredom > self.boredom_threshold:
            return "bored"
        elif randrange(2) == 0:
            return "randomly annoyed"
        else:
            return "happy"


class Dog(Pet):
    sounds = ['Woof', 'Ruff']
    def mood(self):
        if (self.hunger > self.hunger_threshold) and \
           (self.boredom > self.boredom_threshold):
            return "bored and hungry"
        elif self.hunger > self.hunger_threshold:
            return "hungry"
        elif self.boredom > self.boredom_threshold:
            return "bored"
        else:
            return "happy"
    def feed(self):
        Pet.feed(self)
        print("Arf! Thanks!")


class Lab(Dog):
    def fetch(self):
        return "I found the tennis ball!"

    def hi(self):
        print(self.fetch())
        print(self.sounds[randrange(len(self.sounds))])


class Poodle(Dog):
    def dance(self):
        return "Dancin' in circles like poodles do."

    def hi(self):
        print(self.dance())
        super().hi()


d = Lab("Friendly")
d.sounds


d = Lab("Friendly")
p = Poodle("Astro")
for x in [d, p]:
    for _ in range(20):
        x.clock_tick()
    for _ in range(5):
        x.hi()
print(d)
print(p)


pet_types = {'dog': Dog, 'lab': Lab, 'poodle': Poodle, 'cat': Cat}
def play():
    animals = {}
    option = ""
    base_prompt = \
        """Quit
        Adopt <petname_with_no_spaces> <pet_type - choose dog, cat, lab, poodle, bird, or another unknown pet type>
        Greet <petname>
        Teach <petname> <word>
        Feed <petname>

        Choice: """
    feedback = ""
    while True:
        print(feedback)
        feedback = ""
        action = input(base_prompt)
        words = action.split()
        if len(words) > 0:
            command = words[0]
        else:
            command = None
        if command == "Quit":
            print("Exiting...")
            return
        elif command == "Adopt" and len(words) > 1:
            name = words[1]
            if name in animals:
                feedback += "You already have a pet with that name\n"
            else:
                pet_type_name = words[2].lower().strip()
                if pet_type_name in pet_types:
                    pet_class = pet_types[pet_type_name]
                else:
                    pet_class = Pet
                animals[name] = pet_class(name)
        elif command == "Greet" and len(words) > 1:
            name = words[1]
            if name in animals:
                animals[name].hi()
            else:
                feedback += "I didn't recognize that pet name. Please try again.\n"
        elif command == "Teach" and len(words) > 2:
            name = words[1]
            word = words[2]
            if name not in animals:
                feedback += "I didn't recognize that pet name. Please try again."
            else:
                pet = animals[name]
                pet.teach(word)
        elif command == "Feed" and len(words) > 1:
            name = words[1]
            if name in animals:
                animals[name].feed()
            else:
                feedback += "I didn't recognize that pet name. Please try again."
        else:
            feedback+= "I didn't understand that. Please try again."

        for pet in animals.values():
            pet.clock_tick()
            feedback += "\n" + pet.__str__()

play()

