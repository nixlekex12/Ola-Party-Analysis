package ikxd.room;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class StatusNotify extends AndroidMessage<StatusNotify, Builder> {
    public static final ProtoAdapter<StatusNotify> ADAPTER = null;
    public static final Parcelable.Creator<StatusNotify> CREATOR = null;
    public static final Boolean DEFAULT_RE_MATCH = null;
    public static final Long DEFAULT_VOICE_SDK = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean re_match;

    @WireField(adapter = "ikxd.room.UserStatus#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<UserStatus> status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long voice_sdk;

    public static final class Builder extends Message.Builder<StatusNotify, Builder> {
        public boolean re_match;
        public List<UserStatus> status;
        public long voice_sdk;

        public Builder() {
            this.status = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public StatusNotify build() {
            return new StatusNotify(this.status, Boolean.valueOf(this.re_match), Long.valueOf(this.voice_sdk), super.buildUnknownFields());
        }

        public Builder re_match(Boolean r1) {
            this.re_match = r1.booleanValue();
            return this;
        }

        public Builder status(List<UserStatus> r1) {
            Internal.checkElementsNotNull(r1);
            this.status = r1;
            return this;
        }

        public Builder voice_sdk(Long r3) {
            this.voice_sdk = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<StatusNotify> r0 = ProtoAdapter.newMessageAdapter(StatusNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RE_MATCH = Boolean.FALSE;
        DEFAULT_VOICE_SDK = 0L;
    }

    public StatusNotify(List<UserStatus> r2, Boolean r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public StatusNotify(List<UserStatus> r2, Boolean r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.status = Internal.immutableCopyOf("status", r2);
        this.re_match = r3;
        this.voice_sdk = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StatusNotify) == true) goto L8;
        return false;
    L8:
        StatusNotify r6 = (StatusNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.status.equals(r6.status) == false) goto L17;
        if (Internal.equals(this.re_match, r6.re_match) == false) goto L17;
        if (Internal.equals(this.voice_sdk, r6.voice_sdk) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.status.hashCode()) * 37;
        Boolean r2 = this.re_match;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.voice_sdk;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.status = Internal.copyOf(this.status);
        r0.re_match = this.re_match.booleanValue();
        r0.voice_sdk = this.voice_sdk.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
