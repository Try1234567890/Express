package me.tr.express.tokenizer;

import me.tr.express.Express;
import me.tr.express.expression.token.SNumber;
import me.tr.express.expression.token.Token;

import java.util.ArrayList;
import java.util.List;

public class SimpleTokenizer implements Tokenizer {
    private TokenizerOptions options;


    @Override
    public List<Token> tokenize(String str) {
        final List<Token> terms = new ArrayList<>();
        final char[] chars = str.toCharArray();
        String current;

        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            if (Character.isWhitespace(c)) {
                Express.debug("Whitespace at " + i + ", skipping it...");
                continue;
            }

            if (c == ';') {
                Express.debug("; found at " + i + ", getting to next ;");
                Return result = getAlias(chars, i + 1);
                current = result.value();
                i = result.newPos();
                Express.debug("Result found, value: " + current + " (end at " + i + ")");
            } else if (Character.isDigit(c)) {
                Express.debug("Digit found, getting full number...");
                Return result = getNumber(chars, i);
                current = result.value();
                i = result.newPos();
                Express.debug("Result found, value: " + current + " (end at " + i + ")");
                terms.add(new SNumber(Double.parseDouble(current)));
                continue;
            } else {
                Express.debug("Term found at " + i + ": " + c);
                current = String.valueOf(c);
            }


            Token term = Token.registry().get(current);

            if (term != null) {
                Express.debug("Term " + current + " found in registry, adding it...");
                terms.add(term);
            } else Express.debug("Term " + current + " not found in registry, skipping...");
        }

        Express.debug("Parsing complete, total terms found: " + terms.size());
        return terms;
    }

    @Override
    public TokenizerOptions getOptions() {
        if (options == null) {
            options = new TokenizerOptions(this);
        }
        return options;
    }

    /**
     * Get the number starting at the given position.
     * <p>
     * This method reads characters until it
     * finds a non-digit ('.' or ',') character.
     *
     * @param chars The char array to parse number from.
     * @param start The starting position.
     * @return A Return object containing the new position and the number string.
     */
    private Return getNumber(char[] chars, int start) {
        StringBuilder sb = new StringBuilder();
        int i = start;
        for (; i < chars.length; i++) {
            char c = chars[i];
            if (Character.isDigit(c) || c == '.' || c == ',')
                sb.append(c);
            else break;
        }

        String str = sb.toString().replace(",", ".");

        if (str.endsWith(".")) {
            Express.warn("The number '" + str + "' ends with a decimal point. Is it complete?");
            str = str.substring(0, str.length() - 1);
            i--;
        }
        return new Return(i - 1, str);
    }

    /**
     * Get the alias of a term like ;plus; or ;minus;.
     * <p>
     * This method starts at the given position
     * and reads characters until it finds a ';' character,
     *
     * @param chars The char array to parse alias from.
     * @param start The starting position.
     * @return A Return object containing the new position and the alias string (like: ';plus;').
     */
    private Return getAlias(char[] chars, int start) {
        StringBuilder sb = new StringBuilder();
        int i = start;
        for (; i < chars.length; i++) {
            char c = chars[i];
            if (c == ';')
                break;
            sb.append(c);
        }
        String str = sb.toString();
        return new Return(i - 1, str);
    }

    private record Return(int newPos, String value) {
    }
}

















