package net.ihago.room.srv.micup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MicUPNotify extends AndroidMessage<MicUPNotify, Builder> {
    public static final ProtoAdapter<MicUPNotify> ADAPTER = null;
    public static final Parcelable.Creator<MicUPNotify> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.room.srv.micup.ActivityTaskFinishNotify#ADAPTER", tag = 16)
    public final ActivityTaskFinishNotify act_task_finish;

    @WireField(adapter = "net.ihago.room.srv.micup.ChooseSongLibTypeNotify#ADAPTER", tag = 17)
    public final ChooseSongLibTypeNotify choose_song_lib_type;

    @WireField(adapter = "net.ihago.room.srv.micup.DeterminationNotify#ADAPTER", tag = 13)
    public final DeterminationNotify determination;

    @WireField(adapter = "net.ihago.room.srv.micup.GetTheChanceNotify#ADAPTER", tag = 12)
    public final GetTheChanceNotify get_the_chance;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.room.srv.micup.NextRoundNotify#ADAPTER", tag = 11)
    public final NextRoundNotify next_round;

    @WireField(adapter = "net.ihago.room.srv.micup.RevivalNotify#ADAPTER", tag = 15)
    public final RevivalNotify revival;

    @WireField(adapter = "net.ihago.room.srv.micup.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    @WireField(adapter = "net.ihago.room.srv.micup.WaitDetermineNotify#ADAPTER", tag = 14)
    public final WaitDetermineNotify wait_determine;

    public static final class Builder extends Message.Builder<MicUPNotify, Builder> {
        private int _uri_value;
        public ActivityTaskFinishNotify act_task_finish;
        public ChooseSongLibTypeNotify choose_song_lib_type;
        public DeterminationNotify determination;
        public GetTheChanceNotify get_the_chance;
        public Header header;
        public NextRoundNotify next_round;
        public RevivalNotify revival;
        public Uri uri;
        public WaitDetermineNotify wait_determine;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        public Builder act_task_finish(ActivityTaskFinishNotify r1) {
            this.act_task_finish = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MicUPNotify build() {
            return new MicUPNotify(this.header, this.uri, this._uri_value, this.next_round, this.get_the_chance, this.determination, this.wait_determine, this.revival, this.act_task_finish, this.choose_song_lib_type, super.buildUnknownFields());
        }

        public Builder choose_song_lib_type(ChooseSongLibTypeNotify r1) {
            this.choose_song_lib_type = r1;
            return this;
        }

        public Builder determination(DeterminationNotify r1) {
            this.determination = r1;
            return this;
        }

        public Builder get_the_chance(GetTheChanceNotify r1) {
            this.get_the_chance = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder next_round(NextRoundNotify r1) {
            this.next_round = r1;
            return this;
        }

        public Builder revival(RevivalNotify r1) {
            this.revival = r1;
            return this;
        }

        public Builder uri(Uri r2) {
            this.uri = r2;
            if (r2 == Uri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }

        public Builder wait_determine(WaitDetermineNotify r1) {
            this.wait_determine = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MicUPNotify> r0 = ProtoAdapter.newMessageAdapter(MicUPNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.kUriNone;
    }

    public MicUPNotify(Header r13, Uri r14, int r15, NextRoundNotify r16, GetTheChanceNotify r17, DeterminationNotify r18, WaitDetermineNotify r19, RevivalNotify r20, ActivityTaskFinishNotify r21, ChooseSongLibTypeNotify r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public MicUPNotify(Header r2, Uri r3, int r4, NextRoundNotify r5, GetTheChanceNotify r6, DeterminationNotify r7, WaitDetermineNotify r8, RevivalNotify r9, ActivityTaskFinishNotify r10, ChooseSongLibTypeNotify r11, ByteString r12) {
        super(ADAPTER, r12);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.next_round = r5;
        this.get_the_chance = r6;
        this.determination = r7;
        this.wait_determine = r8;
        this.revival = r9;
        this.act_task_finish = r10;
        this.choose_song_lib_type = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MicUPNotify) == true) goto L8;
        return false;
    L8:
        MicUPNotify r6 = (MicUPNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L31;
        if (Internal.equals(this.uri, r6.uri) == false) goto L31;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L31;
        if (Internal.equals(this.next_round, r6.next_round) == false) goto L31;
        if (Internal.equals(this.get_the_chance, r6.get_the_chance) == false) goto L31;
        if (Internal.equals(this.determination, r6.determination) == false) goto L31;
        if (Internal.equals(this.wait_determine, r6.wait_determine) == false) goto L31;
        if (Internal.equals(this.revival, r6.revival) == false) goto L31;
        if (Internal.equals(this.act_task_finish, r6.act_task_finish) == false) goto L31;
        if (Internal.equals(this.choose_song_lib_type, r6.choose_song_lib_type) == false) goto L31;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Uri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        NextRoundNotify r9 = this.next_round;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        GetTheChanceNotify r12 = this.get_the_chance;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        DeterminationNotify r15 = this.determination;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        WaitDetermineNotify r18 = this.wait_determine;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        RevivalNotify r21 = this.revival;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        ActivityTaskFinishNotify r24 = this.act_task_finish;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        ChooseSongLibTypeNotify r27 = this.choose_song_lib_type;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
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
    L41:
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
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.next_round = this.next_round;
        r0.get_the_chance = this.get_the_chance;
        r0.determination = this.determination;
        r0.wait_determine = this.wait_determine;
        r0.revival = this.revival;
        r0.act_task_finish = this.act_task_finish;
        r0.choose_song_lib_type = this.choose_song_lib_type;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
