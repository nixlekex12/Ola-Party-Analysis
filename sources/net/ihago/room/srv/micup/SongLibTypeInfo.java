package net.ihago.room.srv.micup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SongLibTypeInfo extends AndroidMessage<SongLibTypeInfo, Builder> {
    public static final ProtoAdapter<SongLibTypeInfo> ADAPTER = null;
    public static final Parcelable.Creator<SongLibTypeInfo> CREATOR = null;
    public static final Long DEFAULT_ID = null;
    public static final Boolean DEFAULT_IS_HOT = null;
    public static final Boolean DEFAULT_IS_NEW = null;
    public static final String DEFAULT_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean is_hot;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_new;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    public static final class Builder extends Message.Builder<SongLibTypeInfo, Builder> {
        public long id;
        public boolean is_hot;
        public boolean is_new;
        public String name;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SongLibTypeInfo build() {
            return new SongLibTypeInfo(Long.valueOf(this.id), this.name, Boolean.valueOf(this.is_new), Boolean.valueOf(this.is_hot), super.buildUnknownFields());
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder is_hot(Boolean r1) {
            this.is_hot = r1.booleanValue();
            return this;
        }

        public Builder is_new(Boolean r1) {
            this.is_new = r1.booleanValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SongLibTypeInfo> r0 = ProtoAdapter.newMessageAdapter(SongLibTypeInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_NEW = r1;
        DEFAULT_IS_HOT = r1;
    }

    public SongLibTypeInfo(Long r7, String r8, Boolean r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public SongLibTypeInfo(Long r2, String r3, Boolean r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.id = r2;
        this.name = r3;
        this.is_new = r4;
        this.is_hot = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SongLibTypeInfo) == true) goto L8;
        return false;
    L8:
        SongLibTypeInfo r6 = (SongLibTypeInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L19;
        if (Internal.equals(this.name, r6.name) == false) goto L19;
        if (Internal.equals(this.is_new, r6.is_new) == false) goto L19;
        if (Internal.equals(this.is_hot, r6.is_hot) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_new;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.is_hot;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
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
        r0.id = this.id.longValue();
        r0.name = this.name;
        r0.is_new = this.is_new.booleanValue();
        r0.is_hot = this.is_hot.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
