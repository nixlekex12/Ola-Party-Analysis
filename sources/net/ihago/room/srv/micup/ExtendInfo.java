package net.ihago.room.srv.micup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ExtendInfo extends AndroidMessage<ExtendInfo, Builder> {
    public static final ProtoAdapter<ExtendInfo> ADAPTER = null;
    public static final Parcelable.Creator<ExtendInfo> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Integer DEFAULT_DURATION = null;
    public static final String DEFAULT_NICK = "";
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String Avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer Duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String Nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 3)
    public final List<Integer> SongType;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<ExtendInfo, Builder> {
        public String Avatar;
        public int Duration;
        public String Nick;
        public List<Integer> SongType;

        public Builder() {
            this.SongType = Internal.newMutableList();
        }

        public Builder Avatar(String r1) {
            this.Avatar = r1;
            return this;
        }

        public Builder Duration(Integer r1) {
            this.Duration = r1.intValue();
            return this;
        }

        public Builder Nick(String r1) {
            this.Nick = r1;
            return this;
        }

        public Builder SongType(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.SongType = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ExtendInfo build() {
            return new ExtendInfo(this.Nick, this.Avatar, this.SongType, Integer.valueOf(this.Duration), super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<ExtendInfo> r0 = ProtoAdapter.newMessageAdapter(ExtendInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DURATION = 0;
    }

    public ExtendInfo(String r7, String r8, List<Integer> r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ExtendInfo(String r2, String r3, List<Integer> r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.Nick = r2;
        this.Avatar = r3;
        this.SongType = Internal.immutableCopyOf("SongType", r4);
        this.Duration = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ExtendInfo) == true) goto L8;
        return false;
    L8:
        ExtendInfo r6 = (ExtendInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.Nick, r6.Nick) == false) goto L19;
        if (Internal.equals(this.Avatar, r6.Avatar) == false) goto L19;
        if (this.SongType.equals(r6.SongType) == false) goto L19;
        if (Internal.equals(this.Duration, r6.Duration) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.Nick;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.Avatar;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.SongType.hashCode()) * 37;
        Integer r9 = this.Duration;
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
        r0.Nick = this.Nick;
        r0.Avatar = this.Avatar;
        r0.SongType = Internal.copyOf(this.SongType);
        r0.Duration = this.Duration.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
