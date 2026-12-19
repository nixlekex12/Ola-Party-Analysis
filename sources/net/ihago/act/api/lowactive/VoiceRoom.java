package net.ihago.act.api.lowactive;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class VoiceRoom extends AndroidMessage<VoiceRoom, Builder> {
    public static final ProtoAdapter<VoiceRoom> ADAPTER = null;
    public static final Parcelable.Creator<VoiceRoom> CREATOR = null;
    public static final Long DEFAULT_BUBBLE_EXISTS_TIME = null;
    public static final Integer DEFAULT_LIKE_NUM = null;
    public static final Long DEFAULT_MESSAGE_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> avatars;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long bubble_exists_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer like_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long message_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 5)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<VoiceRoom, Builder> {
        public List<String> avatars;
        public long bubble_exists_time;
        public int like_num;
        public long message_time;
        public List<Long> uids;

        public Builder() {
            this.avatars = Internal.newMutableList();
            this.uids = Internal.newMutableList();
        }

        public Builder avatars(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.avatars = r1;
            return this;
        }

        public Builder bubble_exists_time(Long r3) {
            this.bubble_exists_time = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public VoiceRoom build() {
            return new VoiceRoom(this.avatars, Integer.valueOf(this.like_num), Long.valueOf(this.message_time), Long.valueOf(this.bubble_exists_time), this.uids, super.buildUnknownFields());
        }

        public Builder like_num(Integer r1) {
            this.like_num = r1.intValue();
            return this;
        }

        public Builder message_time(Long r3) {
            this.message_time = r3.longValue();
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<VoiceRoom> r0 = ProtoAdapter.newMessageAdapter(VoiceRoom.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LIKE_NUM = 0;
        DEFAULT_MESSAGE_TIME = 0L;
        DEFAULT_BUBBLE_EXISTS_TIME = 0L;
    }

    public VoiceRoom(List<String> r8, Integer r9, Long r10, Long r11, List<Long> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public VoiceRoom(List<String> r2, Integer r3, Long r4, Long r5, List<Long> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.avatars = Internal.immutableCopyOf("avatars", r2);
        this.like_num = r3;
        this.message_time = r4;
        this.bubble_exists_time = r5;
        this.uids = Internal.immutableCopyOf("uids", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof VoiceRoom) == true) goto L8;
        return false;
    L8:
        VoiceRoom r6 = (VoiceRoom) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (this.avatars.equals(r6.avatars) == false) goto L21;
        if (Internal.equals(this.like_num, r6.like_num) == false) goto L21;
        if (Internal.equals(this.message_time, r6.message_time) == false) goto L21;
        if (Internal.equals(this.bubble_exists_time, r6.bubble_exists_time) == false) goto L21;
        if (this.uids.equals(r6.uids) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = ((unknownFields().hashCode() * 37) + this.avatars.hashCode()) * 37;
        Integer r2 = this.like_num;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.message_time;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.bubble_exists_time;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.uids.hashCode();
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
        r0.avatars = Internal.copyOf(this.avatars);
        r0.like_num = this.like_num.intValue();
        r0.message_time = this.message_time.longValue();
        r0.bubble_exists_time = this.bubble_exists_time.longValue();
        r0.uids = Internal.copyOf(this.uids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
