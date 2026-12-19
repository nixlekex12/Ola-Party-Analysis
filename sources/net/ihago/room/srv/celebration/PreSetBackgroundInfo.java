package net.ihago.room.srv.celebration;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PreSetBackgroundInfo extends AndroidMessage<PreSetBackgroundInfo, Builder> {
    public static final ProtoAdapter<PreSetBackgroundInfo> ADAPTER = null;
    public static final Parcelable.Creator<PreSetBackgroundInfo> CREATOR = null;
    public static final Integer DEFAULT_BG_TYPE = null;
    public static final String DEFAULT_PRE_SET_WORD = "";
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer bg_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String pre_set_word;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String url;

    public static final class Builder extends Message.Builder<PreSetBackgroundInfo, Builder> {
        public int bg_type;
        public String pre_set_word;
        public String url;

        public Builder() {
        }

        public Builder bg_type(Integer r1) {
            this.bg_type = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PreSetBackgroundInfo build() {
            return new PreSetBackgroundInfo(Integer.valueOf(this.bg_type), this.pre_set_word, this.url, super.buildUnknownFields());
        }

        public Builder pre_set_word(String r1) {
            this.pre_set_word = r1;
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PreSetBackgroundInfo> r0 = ProtoAdapter.newMessageAdapter(PreSetBackgroundInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BG_TYPE = 0;
    }

    public PreSetBackgroundInfo(Integer r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public PreSetBackgroundInfo(Integer r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.bg_type = r2;
        this.pre_set_word = r3;
        this.url = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PreSetBackgroundInfo) == true) goto L8;
        return false;
    L8:
        PreSetBackgroundInfo r6 = (PreSetBackgroundInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.bg_type, r6.bg_type) == false) goto L17;
        if (Internal.equals(this.pre_set_word, r6.pre_set_word) == false) goto L17;
        if (Internal.equals(this.url, r6.url) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.bg_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.pre_set_word;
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
        r0.bg_type = this.bg_type.intValue();
        r0.pre_set_word = this.pre_set_word;
        r0.url = this.url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
