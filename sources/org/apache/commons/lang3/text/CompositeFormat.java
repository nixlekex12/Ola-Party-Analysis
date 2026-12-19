package org.apache.commons.lang3.text;

import java.text.FieldPosition;
import java.text.Format;
import java.text.ParseException;
import java.text.ParsePosition;

/* JADX INFO: loaded from: classes10.dex */
public class CompositeFormat extends Format {
    private static final long serialVersionUID = -4329119827877627683L;
    private final Format formatter;
    private final Format parser;

    public CompositeFormat(Format r1, Format r2) {
        this.parser = r1;
        this.formatter = r2;
    }

    @Override // java.text.Format
    public StringBuffer format(Object r2, StringBuffer r3, FieldPosition r4) {
        return this.formatter.format(r2, r3, r4);
    }

    public Format getFormatter() {
        return this.formatter;
    }

    public Format getParser() {
        return this.parser;
    }

    @Override // java.text.Format
    public Object parseObject(String r2, ParsePosition r3) {
        return this.parser.parseObject(r2, r3);
    }

    public String reformat(String r1) throws ParseException {
        return format(parseObject(r1));
    }
}
