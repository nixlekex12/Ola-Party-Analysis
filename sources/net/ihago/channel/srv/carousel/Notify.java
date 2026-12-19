package net.ihago.channel.srv.carousel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Notify extends AndroidMessage<Notify, Builder> {
    public static final ProtoAdapter<Notify> ADAPTER = null;
    public static final Parcelable.Creator<Notify> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.carousel.AutoShowNotify#ADAPTER", tag = 17)
    public final AutoShowNotify auto_show_notify;

    @WireField(adapter = "net.ihago.channel.srv.carousel.AutoShowRemindNotify#ADAPTER", tag = 16)
    public final AutoShowRemindNotify auto_show_remind_notify;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.channel.srv.carousel.KickOffNotify#ADAPTER", tag = 14)
    public final KickOffNotify kick_off_notify;

    @WireField(adapter = "net.ihago.channel.srv.carousel.RoleUpdateNotify#ADAPTER", tag = 12)
    public final RoleUpdateNotify role_update_notify;

    @WireField(adapter = "net.ihago.channel.srv.carousel.ShowStartNotify#ADAPTER", tag = 13)
    public final ShowStartNotify show_start_notify;

    @WireField(adapter = "net.ihago.channel.srv.carousel.StopShowRemindNotify#ADAPTER", tag = 15)
    public final StopShowRemindNotify stop_show_remind_notify;

    @WireField(adapter = "net.ihago.channel.srv.carousel.TurnNotify#ADAPTER", tag = 10)
    public final TurnNotify turn;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 3)
    public final List<Integer> uris;

    @WireField(adapter = "net.ihago.channel.srv.carousel.WaitCountNotify#ADAPTER", tag = 11)
    public final WaitCountNotify wait_count_notify;

    public static final class Builder extends Message.Builder<Notify, Builder> {
        public AutoShowNotify auto_show_notify;
        public AutoShowRemindNotify auto_show_remind_notify;
        public Header header;
        public KickOffNotify kick_off_notify;
        public RoleUpdateNotify role_update_notify;
        public ShowStartNotify show_start_notify;
        public StopShowRemindNotify stop_show_remind_notify;
        public TurnNotify turn;
        public int uri;
        public List<Integer> uris;
        public WaitCountNotify wait_count_notify;

        public Builder() {
            this.uris = Internal.newMutableList();
        }

        public Builder auto_show_notify(AutoShowNotify r1) {
            this.auto_show_notify = r1;
            return this;
        }

        public Builder auto_show_remind_notify(AutoShowRemindNotify r1) {
            this.auto_show_remind_notify = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Notify build() {
            return new Notify(this.header, Integer.valueOf(this.uri), this.uris, this.turn, this.wait_count_notify, this.role_update_notify, this.show_start_notify, this.kick_off_notify, this.stop_show_remind_notify, this.auto_show_remind_notify, this.auto_show_notify, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder kick_off_notify(KickOffNotify r1) {
            this.kick_off_notify = r1;
            return this;
        }

        public Builder role_update_notify(RoleUpdateNotify r1) {
            this.role_update_notify = r1;
            return this;
        }

        public Builder show_start_notify(ShowStartNotify r1) {
            this.show_start_notify = r1;
            return this;
        }

        public Builder stop_show_remind_notify(StopShowRemindNotify r1) {
            this.stop_show_remind_notify = r1;
            return this;
        }

        public Builder turn(TurnNotify r1) {
            this.turn = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }

        public Builder uris(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.uris = r1;
            return this;
        }

        public Builder wait_count_notify(WaitCountNotify r1) {
            this.wait_count_notify = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Notify> r0 = ProtoAdapter.newMessageAdapter(Notify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public Notify(Header r14, Integer r15, List<Integer> r16, TurnNotify r17, WaitCountNotify r18, RoleUpdateNotify r19, ShowStartNotify r20, KickOffNotify r21, StopShowRemindNotify r22, AutoShowRemindNotify r23, AutoShowNotify r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public Notify(Header r2, Integer r3, List<Integer> r4, TurnNotify r5, WaitCountNotify r6, RoleUpdateNotify r7, ShowStartNotify r8, KickOffNotify r9, StopShowRemindNotify r10, AutoShowRemindNotify r11, AutoShowNotify r12, ByteString r13) {
        super(ADAPTER, r13);
        this.header = r2;
        this.uri = r3;
        this.uris = Internal.immutableCopyOf("uris", r4);
        this.turn = r5;
        this.wait_count_notify = r6;
        this.role_update_notify = r7;
        this.show_start_notify = r8;
        this.kick_off_notify = r9;
        this.stop_show_remind_notify = r10;
        this.auto_show_remind_notify = r11;
        this.auto_show_notify = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Notify) == true) goto L8;
        return false;
    L8:
        Notify r6 = (Notify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L33;
        if (Internal.equals(this.uri, r6.uri) == false) goto L33;
        if (this.uris.equals(r6.uris) == false) goto L33;
        if (Internal.equals(this.turn, r6.turn) == false) goto L33;
        if (Internal.equals(this.wait_count_notify, r6.wait_count_notify) == false) goto L33;
        if (Internal.equals(this.role_update_notify, r6.role_update_notify) == false) goto L33;
        if (Internal.equals(this.show_start_notify, r6.show_start_notify) == false) goto L33;
        if (Internal.equals(this.kick_off_notify, r6.kick_off_notify) == false) goto L33;
        if (Internal.equals(this.stop_show_remind_notify, r6.stop_show_remind_notify) == false) goto L33;
        if (Internal.equals(this.auto_show_remind_notify, r6.auto_show_remind_notify) == false) goto L33;
        if (Internal.equals(this.auto_show_notify, r6.auto_show_notify) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.uris.hashCode()) * 37;
        TurnNotify r9 = this.turn;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        WaitCountNotify r12 = this.wait_count_notify;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        RoleUpdateNotify r15 = this.role_update_notify;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        ShowStartNotify r18 = this.show_start_notify;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        KickOffNotify r21 = this.kick_off_notify;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        StopShowRemindNotify r24 = this.stop_show_remind_notify;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        AutoShowRemindNotify r27 = this.auto_show_remind_notify;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        AutoShowNotify r30 = this.auto_show_notify;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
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
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.header = this.header;
        r0.uri = this.uri.intValue();
        r0.uris = Internal.copyOf(this.uris);
        r0.turn = this.turn;
        r0.wait_count_notify = this.wait_count_notify;
        r0.role_update_notify = this.role_update_notify;
        r0.show_start_notify = this.show_start_notify;
        r0.kick_off_notify = this.kick_off_notify;
        r0.stop_show_remind_notify = this.stop_show_remind_notify;
        r0.auto_show_remind_notify = this.auto_show_remind_notify;
        r0.auto_show_notify = this.auto_show_notify;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
