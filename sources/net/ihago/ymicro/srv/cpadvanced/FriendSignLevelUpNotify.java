package net.ihago.ymicro.srv.cpadvanced;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FriendSignLevelUpNotify extends AndroidMessage<FriendSignLevelUpNotify, Builder> {
    public static final ProtoAdapter<FriendSignLevelUpNotify> ADAPTER = null;
    public static final Parcelable.Creator<FriendSignLevelUpNotify> CREATOR = null;
    public static final Long DEFAULT_PEER_UID = null;
    public static final Long DEFAULT_UID = null;
    public static final String DEFAULT_UP_NOTIFY_TITLE = "";
    public static final String DEFAULT_UP_TASK_CONTENT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.srv.cpadvanced.FriendSignMeta#ADAPTER", tag = 3)
    public final FriendSignMeta friend_sign_meta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long peer_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 8)
    public final List<String> reward_bigemoji_urls;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String up_notify_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String up_task_content;

    public static final class Builder extends Message.Builder<FriendSignLevelUpNotify, Builder> {
        public FriendSignMeta friend_sign_meta;
        public long peer_uid;
        public List<String> reward_bigemoji_urls;
        public long uid;
        public String up_notify_title;
        public String up_task_content;

        public Builder() {
            this.reward_bigemoji_urls = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FriendSignLevelUpNotify build() {
            return new FriendSignLevelUpNotify(Long.valueOf(this.uid), Long.valueOf(this.peer_uid), this.friend_sign_meta, this.up_notify_title, this.up_task_content, this.reward_bigemoji_urls, super.buildUnknownFields());
        }

        public Builder friend_sign_meta(FriendSignMeta r1) {
            this.friend_sign_meta = r1;
            return this;
        }

        public Builder peer_uid(Long r3) {
            this.peer_uid = r3.longValue();
            return this;
        }

        public Builder reward_bigemoji_urls(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.reward_bigemoji_urls = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder up_notify_title(String r1) {
            this.up_notify_title = r1;
            return this;
        }

        public Builder up_task_content(String r1) {
            this.up_task_content = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FriendSignLevelUpNotify> r0 = ProtoAdapter.newMessageAdapter(FriendSignLevelUpNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_PEER_UID = 0L;
    }

    public FriendSignLevelUpNotify(Long r9, Long r10, FriendSignMeta r11, String r12, String r13, List<String> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public FriendSignLevelUpNotify(Long r2, Long r3, FriendSignMeta r4, String r5, String r6, List<String> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.uid = r2;
        this.peer_uid = r3;
        this.friend_sign_meta = r4;
        this.up_notify_title = r5;
        this.up_task_content = r6;
        this.reward_bigemoji_urls = Internal.immutableCopyOf("reward_bigemoji_urls", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FriendSignLevelUpNotify) == true) goto L8;
        return false;
    L8:
        FriendSignLevelUpNotify r6 = (FriendSignLevelUpNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.peer_uid, r6.peer_uid) == false) goto L23;
        if (Internal.equals(this.friend_sign_meta, r6.friend_sign_meta) == false) goto L23;
        if (Internal.equals(this.up_notify_title, r6.up_notify_title) == false) goto L23;
        if (Internal.equals(this.up_task_content, r6.up_task_content) == false) goto L23;
        if (this.reward_bigemoji_urls.equals(r6.reward_bigemoji_urls) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.peer_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        FriendSignMeta r9 = this.friend_sign_meta;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.up_notify_title;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.up_task_content;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this.reward_bigemoji_urls.hashCode();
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
        r0.uid = this.uid.longValue();
        r0.peer_uid = this.peer_uid.longValue();
        r0.friend_sign_meta = this.friend_sign_meta;
        r0.up_notify_title = this.up_notify_title;
        r0.up_task_content = this.up_task_content;
        r0.reward_bigemoji_urls = Internal.copyOf(this.reward_bigemoji_urls);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
