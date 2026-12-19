package net.ihago.room.api.relationchainrrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RecGroup4GameFinishedReq extends AndroidMessage<RecGroup4GameFinishedReq, Builder> {
    public static final ProtoAdapter<RecGroup4GameFinishedReq> ADAPTER = null;
    public static final Parcelable.Creator<RecGroup4GameFinishedReq> CREATOR = null;
    public static final Integer DEFAULT_FIRST_TYPE = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final Boolean DEFAULT_RETURN_HAS_JOINED_GROUP = null;
    public static final Integer DEFAULT_SECOND_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer first_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String game_id;

    @WireField(adapter = "common.Page#ADAPTER", tag = 10)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean return_has_joined_group;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer second_type;

    public static final class Builder extends Message.Builder<RecGroup4GameFinishedReq, Builder> {
        public int first_type;
        public String game_id;
        public Page page;
        public boolean return_has_joined_group;
        public int second_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RecGroup4GameFinishedReq build() {
            return new RecGroup4GameFinishedReq(Integer.valueOf(this.first_type), Integer.valueOf(this.second_type), Boolean.valueOf(this.return_has_joined_group), this.game_id, this.page, super.buildUnknownFields());
        }

        public Builder first_type(Integer r1) {
            this.first_type = r1.intValue();
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder return_has_joined_group(Boolean r1) {
            this.return_has_joined_group = r1.booleanValue();
            return this;
        }

        public Builder second_type(Integer r1) {
            this.second_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RecGroup4GameFinishedReq> r0 = ProtoAdapter.newMessageAdapter(RecGroup4GameFinishedReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FIRST_TYPE = 0;
        DEFAULT_SECOND_TYPE = 0;
        DEFAULT_RETURN_HAS_JOINED_GROUP = Boolean.FALSE;
    }

    public RecGroup4GameFinishedReq(Integer r8, Integer r9, Boolean r10, String r11, Page r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public RecGroup4GameFinishedReq(Integer r2, Integer r3, Boolean r4, String r5, Page r6, ByteString r7) {
        super(ADAPTER, r7);
        this.first_type = r2;
        this.second_type = r3;
        this.return_has_joined_group = r4;
        this.game_id = r5;
        this.page = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RecGroup4GameFinishedReq) == true) goto L8;
        return false;
    L8:
        RecGroup4GameFinishedReq r6 = (RecGroup4GameFinishedReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.first_type, r6.first_type) == false) goto L21;
        if (Internal.equals(this.second_type, r6.second_type) == false) goto L21;
        if (Internal.equals(this.return_has_joined_group, r6.return_has_joined_group) == false) goto L21;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L21;
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.first_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.second_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.return_has_joined_group;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.game_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Page r15 = this.page;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.first_type = this.first_type.intValue();
        r0.second_type = this.second_type.intValue();
        r0.return_has_joined_group = this.return_has_joined_group.booleanValue();
        r0.game_id = this.game_id;
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
