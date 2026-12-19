package com.tradplus.ads.common.serialization.parser;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public interface JSONLexer {
    byte[] bytesValue();

    void close();

    Number decimalValue(boolean r1);

    BigDecimal decimalValue();

    float floatValue();

    char getCurrent();

    int getFeatures();

    Locale getLocale();

    TimeZone getTimeZone();

    String info();

    int intValue();

    Number integerValue();

    boolean isBlankInput();

    boolean isEnabled(int r1);

    boolean isEnabled(Feature r1);

    boolean isRef();

    void jsonCfg(Feature r1, boolean r2);

    long longValue();

    char next();

    void nextToken();

    void nextToken(int r1);

    void nextTokenWithColon();

    void nextTokenWithColon(int r1);

    String numberString();

    int pos();

    void resetStringPosition();

    boolean scanBoolean(char r1);

    BigDecimal scanDecimal(char r1);

    double scanDouble(char r1);

    Enum<?> scanEnum(Class<?> r1, SymbolTable r2, char r3);

    float scanFloat(char r1);

    int scanInt(char r1);

    long scanLong(char r1);

    void scanNumber();

    String scanString(char r1);

    void scanString();

    void scanStringArray(Collection<String> r1, char r2);

    String scanSymbol(SymbolTable r1);

    String scanSymbol(SymbolTable r1, char r2);

    String scanSymbolUnQuoted(SymbolTable r1);

    String scanSymbolWithSeperator(SymbolTable r1, char r2);

    String scanTypeName(SymbolTable r1);

    void setFeatures(int r1);

    void setLocale(Locale r1);

    void setTimeZone(TimeZone r1);

    void skipWhitespace();

    String stringVal();

    int token();

    String tokenName();
}
