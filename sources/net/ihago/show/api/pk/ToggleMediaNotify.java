package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ToggleMediaNotify extends AndroidMessage<ToggleMediaNotify, Builder> {
    public static final ProtoAdapter<ToggleMediaNotify> ADAPTER = null;
    public static final Parcelable.Creator<ToggleMediaNotify> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final MediaStatus DEFAULT_MEDIA_STATUS = null;
    public static final Long DEFAULT_OPERATOR = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _media_status_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String cid;

    @WireField(adapter = "net.ihago.show.api.pk.MediaStatus#ADAPTER", tag = 4)
    public final MediaStatus media_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long operator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<ToggleMediaNotify, Builder> {
        private int _media_status_value;
        public String cid;
        public MediaStatus media_status;
        public long operator;
        public long uid;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._media_status_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ToggleMediaNotify build() {
            return new ToggleMediaNotify(Long.valueOf(this.operator), Long.valueOf(this.uid), this.cid, this.media_status, this._media_status_value, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder media_status(MediaStatus r2) {
            this.media_status = r2;
            if (r2 == MediaStatus.UNRECOGNIZED) goto L5;
            this._media_status_value = r2.getValue();
        L5:
            return this;
        }

        public Builder operator(Long r3) {
            this.operator = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ToggleMediaNotify> r0 = ProtoAdapter.newMessageAdapter(ToggleMediaNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPERATOR = 0L;
        DEFAULT_UID = 0L;
        DEFAULT_MEDIA_STATUS = MediaStatus.MS_All;
    }

    public ToggleMediaNotify(Long r8, Long r9, String r10, MediaStatus r11, int r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public ToggleMediaNotify(Long r2, Long r3, String r4, MediaStatus r5, int r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_MEDIA_STATUS.getValue();
        this.operator = r2;
        this.uid = r3;
        this.cid = r4;
        this.media_status = r5;
        this._media_status_value = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ToggleMediaNotify) == true) goto L8;
        return false;
    L8:
        ToggleMediaNotify r6 = (ToggleMediaNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.operator, r6.operator) == false) goto L21;
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        if (Internal.equals(this.media_status, r6.media_status) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._media_status_value), Integer.valueOf(r6._media_status_value)) == false) goto L21;
        return true;
    }

    public final int getMedia_statusValue() {
        return this._media_status_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.operator;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.cid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        MediaStatus r12 = this.media_status;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this._media_status_value;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.operator = this.operator.longValue();
        r0.uid = this.uid.longValue();
        r0.cid = this.cid;
        r0.media_status = this.media_status;
        Builder.access$002(r0, this._media_status_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
