package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NtAudioMatchCardBarrage extends AndroidMessage<NtAudioMatchCardBarrage, Builder> {
    public static final ProtoAdapter<NtAudioMatchCardBarrage> ADAPTER = null;
    public static final Parcelable.Creator<NtAudioMatchCardBarrage> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_CONTENT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String content;

    public static final class Builder extends Message.Builder<NtAudioMatchCardBarrage, Builder> {
        public String avatar;
        public String content;

        public Builder() {
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NtAudioMatchCardBarrage build() {
            return new NtAudioMatchCardBarrage(this.content, this.avatar, super.buildUnknownFields());
        }

        public Builder content(String r1) {
            this.content = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NtAudioMatchCardBarrage> r0 = ProtoAdapter.newMessageAdapter(NtAudioMatchCardBarrage.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public NtAudioMatchCardBarrage(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public NtAudioMatchCardBarrage(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.content = r2;
        this.avatar = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NtAudioMatchCardBarrage) == true) goto L8;
        return false;
    L8:
        NtAudioMatchCardBarrage r6 = (NtAudioMatchCardBarrage) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.content, r6.content) == false) goto L15;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.content;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.avatar;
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
        r0.content = this.content;
        r0.avatar = this.avatar;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
