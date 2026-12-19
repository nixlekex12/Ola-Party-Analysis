package net.ihago.ktv.srv.popularity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PopLevelAwardConfig extends AndroidMessage<PopLevelAwardConfig, Builder> {
    public static final ProtoAdapter<PopLevelAwardConfig> ADAPTER = null;
    public static final Parcelable.Creator<PopLevelAwardConfig> CREATOR = null;
    public static final String DEFAULT_BACKGROUND_TEXT = "";
    public static final String DEFAULT_BACKGROUND_URL = "";
    public static final String DEFAULT_ICON_TEXT = "";
    public static final String DEFAULT_ICON_URL = "";
    public static final Integer DEFAULT_LEVEL = null;
    public static final String DEFAULT_RECORD_TEXT = "";
    public static final String DEFAULT_RECORD_URL = "";
    public static final Long DEFAULT_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String background_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String background_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String icon_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String record_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String record_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long score;

    @WireField(adapter = "net.ihago.ktv.srv.popularity.ToneQualityConf#ADAPTER", label = WireField.Label.REPEATED, tag = 8)
    public final List<ToneQualityConf> tone_quality_list;

    public static final class Builder extends Message.Builder<PopLevelAwardConfig, Builder> {
        public String background_text;
        public String background_url;
        public String icon_text;
        public String icon_url;
        public int level;
        public String record_text;
        public String record_url;
        public long score;
        public List<ToneQualityConf> tone_quality_list;

        public Builder() {
            this.tone_quality_list = Internal.newMutableList();
        }

        public Builder background_text(String r1) {
            this.background_text = r1;
            return this;
        }

        public Builder background_url(String r1) {
            this.background_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PopLevelAwardConfig build() {
            return new PopLevelAwardConfig(Integer.valueOf(this.level), this.icon_url, this.record_url, this.background_url, this.icon_text, this.record_text, this.background_text, this.tone_quality_list, Long.valueOf(this.score), super.buildUnknownFields());
        }

        public Builder icon_text(String r1) {
            this.icon_text = r1;
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder level(Integer r1) {
            this.level = r1.intValue();
            return this;
        }

        public Builder record_text(String r1) {
            this.record_text = r1;
            return this;
        }

        public Builder record_url(String r1) {
            this.record_url = r1;
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }

        public Builder tone_quality_list(List<ToneQualityConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.tone_quality_list = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PopLevelAwardConfig> r0 = ProtoAdapter.newMessageAdapter(PopLevelAwardConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEVEL = 0;
        DEFAULT_SCORE = 0L;
    }

    public PopLevelAwardConfig(Integer r12, String r13, String r14, String r15, String r16, String r17, String r18, List<ToneQualityConf> r19, Long r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public PopLevelAwardConfig(Integer r2, String r3, String r4, String r5, String r6, String r7, String r8, List<ToneQualityConf> r9, Long r10, ByteString r11) {
        super(ADAPTER, r11);
        this.level = r2;
        this.icon_url = r3;
        this.record_url = r4;
        this.background_url = r5;
        this.icon_text = r6;
        this.record_text = r7;
        this.background_text = r8;
        this.tone_quality_list = Internal.immutableCopyOf("tone_quality_list", r9);
        this.score = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PopLevelAwardConfig) == true) goto L8;
        return false;
    L8:
        PopLevelAwardConfig r6 = (PopLevelAwardConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.level, r6.level) == false) goto L29;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L29;
        if (Internal.equals(this.record_url, r6.record_url) == false) goto L29;
        if (Internal.equals(this.background_url, r6.background_url) == false) goto L29;
        if (Internal.equals(this.icon_text, r6.icon_text) == false) goto L29;
        if (Internal.equals(this.record_text, r6.record_text) == false) goto L29;
        if (Internal.equals(this.background_text, r6.background_text) == false) goto L29;
        if (this.tone_quality_list.equals(r6.tone_quality_list) == false) goto L29;
        if (Internal.equals(this.score, r6.score) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.icon_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.record_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.background_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.icon_text;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.record_text;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.background_text;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((r20 + r22) * 37) + this.tone_quality_list.hashCode()) * 37;
        Long r24 = this.score;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.level = this.level.intValue();
        r0.icon_url = this.icon_url;
        r0.record_url = this.record_url;
        r0.background_url = this.background_url;
        r0.icon_text = this.icon_text;
        r0.record_text = this.record_text;
        r0.background_text = this.background_text;
        r0.tone_quality_list = Internal.copyOf(this.tone_quality_list);
        r0.score = this.score.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
