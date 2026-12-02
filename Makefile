# WILSON BERTONCELLO JUNIOR
# GRR20240430

JAVAC = javac
JAVA = java
TAR = tar

BIN = bin
MAIN = Main.Main

TESTE1 = ./Testes/teste1.txt
TESTE2 = ./Testes/teste2.txt
TESTE3 = ./Testes/teste3.txt
TESTE4 = ./Testes/teste4.txt
TESTE5 = ./Testes/teste5.txt

PDF = Resolução do trabalho.pdf

SRC1 = DNA/*.java GrafoDeFragmentos/*.java Main/*.java
SRC2 = DNA/ GrafoDeFragmentos/ Main/ Makefile "$(PDF)" $(TESTE1) $(TESTE2) $(TESTE3) $(TESTE4) $(TESTE5)

NOME = Trabalho 2 - CI1054 - GRR20240430 - Wilson Bertoncello Junior

all:
	mkdir -p $(BIN)
	$(JAVAC) -encoding UTF-8 -d $(BIN) $(SRC1)

run: all
	$(JAVA) -cp $(BIN) $(MAIN)

tgz: all
	$(TAR) -czvf "$(NOME).tar.gz" $(SRC2)

teste1: all
	$(JAVA) -cp $(BIN) $(MAIN) < $(TESTE1)

teste2: all
	$(JAVA) -cp $(BIN) $(MAIN) < $(TESTE2)

teste3: all
	$(JAVA) -cp $(BIN) $(MAIN) < $(TESTE3)

teste4: all
	$(JAVA) -cp $(BIN) $(MAIN) < $(TESTE4)

teste5: all
	$(JAVA) -cp $(BIN) $(MAIN) < $(TESTE5)

clean:
	rm -rf $(BIN) "$(NOME).tar.gz"