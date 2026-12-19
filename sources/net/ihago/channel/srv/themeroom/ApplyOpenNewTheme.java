package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ApplyOpenNewTheme extends AndroidMessage<ApplyOpenNewTheme, Builder> {
    public static final ProtoAdapter<ApplyOpenNewTheme> ADAPTER = null;
    public static final Parcelable.Creator<ApplyOpenNewTheme> CREATOR = null;
    public static final Long DEFAULT_APPLY_UID = null;
    public static final Integer DEFAULT_THEME_ID = null;
    public static final Integer DEFAULT_THEME_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long apply_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer theme_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer theme_type;

    public static final class Builder extends Message.Builder<ApplyOpenNewTheme, Builder> {
        public long apply_uid;
        public int theme_id;
        public int theme_type;

        public Builder() {
        }

        public Builder apply_uid(Long r3) {
            this.apply_uid = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ApplyOpenNewTheme build() {
            return new ApplyOpenNewTheme(Long.valueOf(this.apply_uid), Integer.valueOf(this.theme_id), Integer.valueOf(this.theme_type), super.buildUnknownFields());
        }

        public Builder theme_id(Integer r1) {
            this.theme_id = r1.intValue();
            return this;
        }

        public Builder theme_type(Integer r1) {
            this.theme_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ApplyOpenNewTheme> r0 = ProtoAdapter.newMessageAdapter(ApplyOpenNewTheme.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_APPLY_UID = 0L;
        DEFAULT_THEME_ID = 0;
        DEFAULT_THEME_TYPE = 0;
    }

    public ApplyOpenNewTheme(Long r2, Integer r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ApplyOpenNewTheme(Long r2, Integer r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.apply_uid = r2;
        this.theme_id = r3;
        this.theme_type = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ApplyOpenNewTheme) == true) goto L8;
        return false;
    L8:
        ApplyOpenNewTheme r6 = (ApplyOpenNewTheme) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.apply_uid, r6.apply_uid) == false) goto L17;
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L17;
        if (Internal.equals(this.theme_type, r6.theme_type) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.apply_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.theme_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.theme_type;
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
        r0.apply_uid = this.apply_uid.longValue();
        r0.theme_id = this.theme_id.intValue();
        r0.theme_type = this.theme_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
