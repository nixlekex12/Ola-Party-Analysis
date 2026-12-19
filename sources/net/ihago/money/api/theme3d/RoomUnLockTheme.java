package net.ihago.money.api.theme3d;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomUnLockTheme extends AndroidMessage<RoomUnLockTheme, Builder> {
    public static final ProtoAdapter<RoomUnLockTheme> ADAPTER = null;
    public static final Parcelable.Creator<RoomUnLockTheme> CREATOR = null;
    public static final String DEFAULT_PIC = "";
    public static final String DEFAULT_THEME_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String pic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String theme_id;

    public static final class Builder extends Message.Builder<RoomUnLockTheme, Builder> {
        public String pic;
        public String theme_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomUnLockTheme build() {
            return new RoomUnLockTheme(this.theme_id, this.pic, super.buildUnknownFields());
        }

        public Builder pic(String r1) {
            this.pic = r1;
            return this;
        }

        public Builder theme_id(String r1) {
            this.theme_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RoomUnLockTheme> r0 = ProtoAdapter.newMessageAdapter(RoomUnLockTheme.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RoomUnLockTheme(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public RoomUnLockTheme(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.theme_id = r2;
        this.pic = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomUnLockTheme) == true) goto L8;
        return false;
    L8:
        RoomUnLockTheme r6 = (RoomUnLockTheme) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L15;
        if (Internal.equals(this.pic, r6.pic) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.theme_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.pic;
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
        r0.theme_id = this.theme_id;
        r0.pic = this.pic;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
