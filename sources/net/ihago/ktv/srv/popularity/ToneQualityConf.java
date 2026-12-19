package net.ihago.ktv.srv.popularity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ToneQualityConf extends AndroidMessage<ToneQualityConf, Builder> {
    public static final ProtoAdapter<ToneQualityConf> ADAPTER = null;
    public static final Parcelable.Creator<ToneQualityConf> CREATOR = null;
    public static final ToneQuality DEFAULT_LEVEL = null;
    public static final String DEFAULT_TEXT = "";
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _level_value;

    @WireField(adapter = "net.ihago.ktv.srv.popularity.ToneQuality#ADAPTER", tag = 1)
    public final ToneQuality level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String url;

    public static final class Builder extends Message.Builder<ToneQualityConf, Builder> {
        private int _level_value;
        public ToneQuality level;
        public String text;
        public String url;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._level_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ToneQualityConf build() {
            return new ToneQualityConf(this.level, this._level_value, this.text, this.url, super.buildUnknownFields());
        }

        public Builder level(ToneQuality r2) {
            this.level = r2;
            if (r2 == ToneQuality.UNRECOGNIZED) goto L5;
            this._level_value = r2.getValue();
        L5:
            return this;
        }

        public Builder text(String r1) {
            this.text = r1;
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ToneQualityConf> r0 = ProtoAdapter.newMessageAdapter(ToneQualityConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEVEL = ToneQuality.TONE_QUALITY_NONE;
    }

    public ToneQualityConf(ToneQuality r7, int r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ToneQualityConf(ToneQuality r2, int r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_LEVEL.getValue();
        this.level = r2;
        this._level_value = r3;
        this.text = r4;
        this.url = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ToneQualityConf) == true) goto L8;
        return false;
    L8:
        ToneQualityConf r6 = (ToneQualityConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.level, r6.level) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._level_value), Integer.valueOf(r6._level_value)) == false) goto L19;
        if (Internal.equals(this.text, r6.text) == false) goto L19;
        if (Internal.equals(this.url, r6.url) == false) goto L19;
        return true;
    }

    public final int getLevelValue() {
        return this._level_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        ToneQuality r2 = this.level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._level_value) * 37;
        String r6 = this.text;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.url;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.level = this.level;
        Builder.access$002(r0, this._level_value);
        r0.text = this.text;
        r0.url = this.url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
