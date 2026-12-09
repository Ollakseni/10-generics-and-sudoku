package sudoku;

import grid.Grid;

/**
 * This exercise has been heavily inspired by the programming exercises in the
 * MOOC course held by the University of Helsinki:
 *
 * https://ohjelmointi-24.mooc.fi/osa-5/1-lisaa-listoja
 * https://programming-24.mooc.fi/part-5/1-more-lists
 *
 * In the original exercise, the focus is in validating the different rows,
 * columns and subgrids of a Sudoku board represented as nested lists. This
 * exercise takes a bit different approach by separating the logic of the Sudoku
 * game into this class and using the Grid class to store the numbers in a
 * two-dimensional grid.
 */
public class Sudoku {


    // SUDOKU-LUOKAN TARVITSISI TIETÄÄ MISTÄ MIHIN NUMEROARVOT SAA OLLA
    // MINKÄ KOKOINEN YKSITTÄINEN NUMERO BOKSI JA KUINKA MONTA BOKSIA
    // KOKO SUDOKU PELISSÄ ON
    private static int size = 9; // RUUDUKON LEVEYS JA KORKEUS
    private static int boxSIZE = 3; // 3x3 OSANELIÖN LEVEYS JA KORKEUS
    private static int minNUMBER = 1; // PIENIN SALLITTU NUMERO
    private static int maxNUMBER = 9; // SUURIN SALLITTU NUMERO



    // The Sudoku uses the Grid class to store the numbers on the board:
    private final Grid<Integer> board;

    /**
     * Creates a new Sudoku board with the given numbers. The board is a 9x9 grid
     * where each cell can contain a number from 1 to 9. The given board can be
     * partially filled, but it must be a valid Sudoku board.
     *
     * @param board a partially filled Sudoku board
     */
    public Sudoku(Grid<Integer> board) {
        this.board = board;
    }

    /**
     * This method places the given number in the given row and column. The row and
     * column indices are zero-based, so they should be in the range of 0-8. The
     * number should be between 1 and 9. If the number is already in the same row,
     * column or 3x3 subgrid, the method should throws an IllegalArgumentException.
     *
     * @param row    the row index (0-8)
     * @param col    the column index (0-8)
     * @param number the number to place in the cell (1-9)
     * @throws IllegalArgumentException if the number cannot be placed
     */
    public void setNumber(int row, int col, int number) throws IllegalArgumentException {
        /*
         * Before placing the number, you should check that the number is not already
         * in the same row, column or 3x3 subgrid. You should also check that the given
         * row and column are within the bounds of the board and that the number is
         * between 1 and 9. If any of these conditions are not met, you should throw an
         * IllegalArgumentException.
         *
         * You will likely want to create separate private methods for checking the row,
         * column and subgrid!
         */

        // TODO: use the board object to check if the given number can be placed

        // 1. TARKISTETAAN ENSIN, ETTÄ RIVI JA SARAKE OVAT LAUDAN SISÄLLÄ
        checkPosition(row, col);
        // 2. TARKISTETAAN, ETTÄ NUMERO ON VÄLILLÄ 1-9
        if(number < minNUMBER || number > maxNUMBER) {
            throw new IllegalArgumentException();
        }
        // 3. TARKISTETAAN, ETTÄ NUMERO EI JO ESIINNY SAMALLA RIVILLÄ
        if(rowContains(row, number)) {
            throw new IllegalArgumentException();  
        }
        // 4. TARKISTETAAN, ETTÄ NUMERO EI JO ESIINNY SAMASSA KOLUMNISSA
        if(columnContains(col, number)) {
            throw new IllegalArgumentException();  
        }
        // 5. PITÄISI TARKISTAA ETTÄ SAMASSA 3X3 OSANELIÖSSÄ EI JO OLE TUOTA
        // SAMAA LUKUA
        if(boxContains(row, col, number)) {
            throw new IllegalArgumentException();  
        }

        board.set(row, col, number);
    }

    private boolean boxContains(int row, int col, int number) {
        return countInBox(row, col, number) > 0;
    }

    private int countInBox(int row, int col, int number) {
        int startRow = (row / boxSIZE) * boxSIZE;
        int startCol = (col / boxSIZE) * boxSIZE;
        // KUINKA MONTA KERTAA ARVO OLI BOKSISSA
        int count = 0;

        for (int r = startRow; r < startRow + boxSIZE; r++) {
            for (int c = startCol; c < startCol + boxSIZE; c++) {
                if(isNumberAt(r, c, number)) {
                    count++;
                }
            }    
        }
        return count;
    }



    public boolean columnContains(int col, int number) {
        return countInColumn(col, number) > 0;
    }

    public boolean rowContains(int row, int number) {
        return countInRow(row, number) > 0;
    }

    // COUNT IN ROW LASKEE MONTAKO KERTAA NUMERO ESIINTYY SAMALLA RIVILLÄ
    private int countInRow(int row, int number) {
        int count = 0;
        for (int col = 0; col < size; col++) {
            if(isNumberAt(row, col, number)) {
                count++;
            }
        }
        return count;
    } 

    // COUNT IN ROW LASKEE MONTAKO KERTAA NUMERO ESIINTYY SAMALLA RIVILLÄ
    private int countInColumn(int col, int number) {
        int count = 0;
        for (int row = 0; row < size; row++) {
            if(isNumberAt(row, col, number)) {
                count++;
            }
        }
        return count;
    } 

    // ONKO ANNETUSSA RUUDUKOSSA TUO NUMERO
    private boolean isNumberAt(int row, int col, int number) {
        Integer value = board.get(row, col);
        return value != null && value.intValue() == number;
    }


    private void checkPosition(int row, int col) {
        if(row < 0 || row >= size || col < 0 || col >= size) {
            throw new IllegalArgumentException();
        }
    }


    /**
     * This method returns the number in the given row and column. If the cell is
     * empty, the method returns null.
     *
     * @param row the row index (0-8)
     * @param col the column index (0-8)
     * @return the number in the cell or null if the cell is empty
     */
    public Integer getNumber(int row, int col) throws IllegalArgumentException {
        // TODO: use the board object to get the number in the given row and column
        checkPosition(row, col);
        return board.get(row, col);
    }

    /**
     * This method checks if the Sudoku board is solved. The board is solved if all
     * cells are filled and the numbers are valid.
     *
     * @return true if the board is solved, false otherwise
     */
    public boolean isSolved() {
        // PITÄISI TAAS KÄYDÄ LÄPI KOKO SUDOKU PÖYTÄ ELI KAKSI
        // SISÄKKÄISTÄ FOR LAUSETTA

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                
                // ARVON HAKEMINEN BOARDIN GET METODILLA
                Integer number = board.get(row, col);
                if(number == null) {
                    return false;
                }
                // TARKISTETAAN LUKUMÄÄRÄT RIVILLÄ JA KOLUMNISSA OK
                // SEKÄ OSANELIÖSSÄ
                if(countInRow(row, number) != 1 ||
                   countInColumn(col, number) != 1 ||
                   countInBox(row, col, number) != 1) {
                    return false;
                   }
            }
        }
        return true; 
    }

    /**
     * This method returns a string representation of the Sudoku board. The board
     * should be formatted as a 9x9 grid with the numbers separated by spaces. Empty
     * cells should be represented with a dot. Pipes and dashes should be used to
     * separate the 3x3 subgrids. For example:
     *
     * 2 6 7 | 8 3 9 | 5 . 4
     * 9 8 3 | 5 1 . | 6 . 2
     * 4 5 1 | 6 . . | 8 3 9
     * ------ ------- ------
     * 5 1 9 | . 4 6 | 3 2 8
     * 8 . 2 | 1 . 5 | 7 . 6
     * 6 7 4 | 3 2 . | . . 5
     * ------ ------- ------
     * . . . | 4 5 7 | 2 6 3
     * 3 2 . | . 8 . | . 5 7
     * 7 4 5 | . . 3 | 9 . 1
     *
     * The game above has been borrowed from the mooc course held by the University
     * of Helsinki. https://ohjelmointi-24.mooc.fi/osa-5/1-lisaa-listoja
     */
    @Override
    public String toString() {
        // TULOSTUKSEN VOISI TEHDÄ PERUS STRING LUOKALLA TAI SITTEN TAPAUS,
        // JOSSA STRINGIIN KOKOAJAN LISÄILLÄÄN JOTAIN, NIIN STRINGBUILDER ON
        // VÄHÄN LOOGISEMPI JA SUORITUSKYKYISEMPI, KOSKA PERUS STRING ON IMMUTABLE
        // ELI PERUS STRINGIÄ EI VOI MUUTTAA MUUTEN KUIN, ETTÄ TEHDÄÄN AINA KOPIO

        StringBuilder sb = new StringBuilder();

        for (int row = 0; row < size; row++) {
            // JOS OLLAAN SUDOKUN EKALLA RIVILLÄ JA TARKEMMIN 3 JA 7
            // HALUTAAN ----- MERKIT
            if(row > 0 && (row % boxSIZE == 0)) {
                sb.append("------ ------ ------\n");
            }
        
            for (int col = 0; col < size; col++) {
                // PYSTYEROTINMERKIT
                if(col > 0 && (col % boxSIZE == 0)) {
                    sb.append("| ");
                }
                // TÄSSÄ KOHDEN PITÄISI KAIVAA VARSINAINEN SOLUN ARVO TÄSSÄ KOHTAA
                // MISTÄ HAETTAISIIN YHDEN SOLUN ARVO?
                Integer numero = board.get(row, col);
                if(numero == null) {
                        // LISÄTÄÄN STRINGBUILDERIIN PISTE MERKKI
                    sb.append(".");
                } else {
                    // ARVON TULOSTUS
                    sb.append(numero.toString());
                }
                if(col < size - 1) {
                    sb.append(" ");
                }
            }
            sb.append("\n");  
        }
        return sb.toString();

    }
}
