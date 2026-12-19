package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PkInfo extends AndroidMessage<PkInfo, Builder> {
    public static final ProtoAdapter<PkInfo> ADAPTER = null;
    public static final Parcelable.Creator<PkInfo> CREATOR = null;
    public static final Integer DEFAULT_CHARM = null;
    public static final String DEFAULT_LABEL_ICON = "";
    public static final String DEFAULT_LABEL_JUMP = "";
    public static final Integer DEFAULT_PK_RESULT = null;
    public static final String DEFAULT_ROOM_ID = "";
    public static final Long DEFAULT_UID = null;
    public static final Long DEFAULT_WIN_TIMES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer charm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 5)
    public final List<String> contribution_avatars;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 4)
    public final List<Long> contribution_uids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String label_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String label_jump;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer pk_result;

    @WireField(adapter = "net.ihago.show.api.pk.PropAction#ADAPTER", tag = 10)
    public final PropAction prop_action;

    @WireField(adapter = "net.ihago.show.api.pk.PropAction#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<PropAction> prop_action_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String room_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long win_times;

    public static final class Builder extends Message.Builder<PkInfo, Builder> {
        public int charm;
        public List<String> contribution_avatars;
        public List<Long> contribution_uids;
        public String label_icon;
        public String label_jump;
        public int pk_result;
        public PropAction prop_action;
        public List<PropAction> prop_action_v2;
        public String room_id;
        public long uid;
        public long win_times;

        public Builder() {
            this.contribution_uids = Internal.newMutableList();
            this.contribution_avatars = Internal.newMutableList();
            this.prop_action_v2 = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PkInfo build() {
            return new PkInfo(Long.valueOf(this.uid), this.room_id, Integer.valueOf(this.charm), this.contribution_uids, this.contribution_avatars, Integer.valueOf(this.pk_result), Long.valueOf(this.win_times), this.prop_action, this.prop_action_v2, this.label_icon, this.label_jump, super.buildUnknownFields());
        }

        public Builder charm(Integer r1) {
            this.charm = r1.intValue();
            return this;
        }

        public Builder contribution_avatars(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.contribution_avatars = r1;
            return this;
        }

        public Builder contribution_uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.contribution_uids = r1;
            return this;
        }

        public Builder label_icon(String r1) {
            this.label_icon = r1;
            return this;
        }

        public Builder label_jump(String r1) {
            this.label_jump = r1;
            return this;
        }

        public Builder pk_result(Integer r1) {
            this.pk_result = r1.intValue();
            return this;
        }

        public Builder prop_action(PropAction r1) {
            this.prop_action = r1;
            return this;
        }

        public Builder prop_action_v2(List<PropAction> r1) {
            Internal.checkElementsNotNull(r1);
            this.prop_action_v2 = r1;
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder win_times(Long r3) {
            this.win_times = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PkInfo> r0 = ProtoAdapter.newMessageAdapter(PkInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_CHARM = 0;
        DEFAULT_PK_RESULT = 0;
        DEFAULT_WIN_TIMES = 0L;
    }

    public PkInfo(Long r14, String r15, Integer r16, List<Long> r17, List<String> r18, Integer r19, Long r20, PropAction r21, List<PropAction> r22, String r23, String r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public PkInfo(Long r2, String r3, Integer r4, List<Long> r5, List<String> r6, Integer r7, Long r8, PropAction r9, List<PropAction> r10, String r11, String r12, ByteString r13) {
        super(ADAPTER, r13);
        this.uid = r2;
        this.room_id = r3;
        this.charm = r4;
        this.contribution_uids = Internal.immutableCopyOf("contribution_uids", r5);
        this.contribution_avatars = Internal.immutableCopyOf("contribution_avatars", r6);
        this.pk_result = r7;
        this.win_times = r8;
        this.prop_action = r9;
        this.prop_action_v2 = Internal.immutableCopyOf("prop_action_v2", r10);
        this.label_icon = r11;
        this.label_jump = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PkInfo) == true) goto L8;
        return false;
    L8:
        PkInfo r6 = (PkInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L33;
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L33;
        if (Internal.equals(this.charm, r6.charm) == false) goto L33;
        if (this.contribution_uids.equals(r6.contribution_uids) == false) goto L33;
        if (this.contribution_avatars.equals(r6.contribution_avatars) == false) goto L33;
        if (Internal.equals(this.pk_result, r6.pk_result) == false) goto L33;
        if (Internal.equals(this.win_times, r6.win_times) == false) goto L33;
        if (Internal.equals(this.prop_action, r6.prop_action) == false) goto L33;
        if (this.prop_action_v2.equals(r6.prop_action_v2) == false) goto L33;
        if (Internal.equals(this.label_icon, r6.label_icon) == false) goto L33;
        if (Internal.equals(this.label_jump, r6.label_jump) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.room_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.charm;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((((r8 + r10) * 37) + this.contribution_uids.hashCode()) * 37) + this.contribution_avatars.hashCode()) * 37;
        Integer r12 = this.pk_result;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.win_times;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        PropAction r18 = this.prop_action;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this.prop_action_v2.hashCode()) * 37;
        String r21 = this.label_icon;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.label_jump;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L37:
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
        r0.room_id = this.room_id;
        r0.charm = this.charm.intValue();
        r0.contribution_uids = Internal.copyOf(this.contribution_uids);
        r0.contribution_avatars = Internal.copyOf(this.contribution_avatars);
        r0.pk_result = this.pk_result.intValue();
        r0.win_times = this.win_times.longValue();
        r0.prop_action = this.prop_action;
        r0.prop_action_v2 = Internal.copyOf(this.prop_action_v2);
        r0.label_icon = this.label_icon;
        r0.label_jump = this.label_jump;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
