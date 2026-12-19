package com.ycloud.player.option.format;

import com.ycloud.player.option.AvFormatOption;

/* JADX INFO: loaded from: classes4.dex */
public final class AvFormatOption_HttpDetectRangeSupport implements AvFormatOption {
    public static AvFormatOption_HttpDetectRangeSupport Disable;
    public static AvFormatOption_HttpDetectRangeSupport Enable;
    private final String mValue;

    static {
        Enable = new AvFormatOption_HttpDetectRangeSupport("1");
        Disable = new AvFormatOption_HttpDetectRangeSupport("0");
    }

    public AvFormatOption_HttpDetectRangeSupport(String r1) {
        this.mValue = r1;
    }

    @Override // com.ycloud.player.option.AvFormatOption
    public String getName() {
        return "http-detect-range-support";
    }

    @Override // com.ycloud.player.option.AvFormatOption
    public String getValue() {
        return this.mValue;
    }
}
