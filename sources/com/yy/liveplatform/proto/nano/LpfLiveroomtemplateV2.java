package com.yy.liveplatform.proto.nano;

import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.a;
import com.google.protobuf.nano.f;
import com.google.protobuf.nano.h;
import com.google.protobuf.nano.k;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public interface LpfLiveroomtemplateV2 {

    public static final class AudienceLineStreamInfo extends h {
        private static volatile AudienceLineStreamInfo[] _emptyArray;
        public AudienceStreamInfo[] audienceStreamInfos;
        public String lineId;
        public int serviceProvider;

        public AudienceLineStreamInfo() {
            clear();
        }

        public static AudienceLineStreamInfo[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new AudienceLineStreamInfo[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static AudienceLineStreamInfo parseFrom(a r1) throws IOException {
            return new AudienceLineStreamInfo().mergeFrom(r1);
        }

        public static AudienceLineStreamInfo parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (AudienceLineStreamInfo) h.mergeFrom(new AudienceLineStreamInfo(), r1);
        }

        public AudienceLineStreamInfo clear() {
            this.lineId = "";
            this.serviceProvider = 0;
            this.audienceStreamInfos = AudienceStreamInfo.emptyArray();
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            if (this.lineId.equals("") == true) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(1, this.lineId);
        L5:
            int r1 = this.serviceProvider;
            if (r1 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(2, r1);
        L8:
            AudienceStreamInfo[] r2 = this.audienceStreamInfos;
            if (r2 != null) goto L11;
        L19:
            return r0;
        L11:
            if (r2.length <= 0) goto L19;
            int r3 = 0;
        L13:
            AudienceStreamInfo[] r4 = this.audienceStreamInfos;
            if (r3 >= r4.length) goto L19;
            AudienceStreamInfo r5 = r4[r3];
            if (r5 == null) goto L18;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(3, r5);
        L18:
            r3 = r3 + 1;
            goto L13
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public AudienceLineStreamInfo mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L39;
            if (r0 != 10) goto L7;
            this.lineId = r6.readString();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            int r1 = r6.readInt32();
            if (r1 == 0) goto L37;
            if (r1 == 1) goto L37;
            if (r1 == 2) goto L37;
            if (r1 == 3) goto L37;
            if (r1 == 4) goto L37;
            if (r1 != 5) goto L2;
        L37:
            this.serviceProvider = r1;
            goto L2
        L9:
            if (r0 != 26) goto L11;
            int r2 = k.getRepeatedFieldArrayLength(r6, 26);
            AudienceStreamInfo[] r3 = this.audienceStreamInfos;
            if (r3 != null) goto L16;
            int r4 = 0;
        L17:
            int r5 = r2 + r4;
            AudienceStreamInfo[] r7 = new AudienceStreamInfo[r5];
            if (r4 == 0) goto L21;
            System.arraycopy(r3, 0, r7, 0, r4);
        L21:
            if (r4 >= (r5 - 1)) goto L23;
            AudienceStreamInfo r8 = new AudienceStreamInfo();
            r7[r4] = r8;
            r6.readMessage(r8);
            r6.readTag();
            r4 = r4 + 1;
            goto L21
        L23:
            AudienceStreamInfo r9 = new AudienceStreamInfo();
            r7[r4] = r9;
            r6.readMessage(r9);
            this.audienceStreamInfos = r7;
            goto L2
        L16:
            r4 = r3.length;
            goto L17
        L11:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L39:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            if (this.lineId.equals("") == true) goto L5;
            r4.writeString(1, this.lineId);
        L5:
            int r0 = this.serviceProvider;
            if (r0 == 0) goto L8;
            r4.writeInt32(2, r0);
        L8:
            AudienceStreamInfo[] r1 = this.audienceStreamInfos;
            if (r1 != null) goto L11;
        L19:
            super.writeTo(r4);
            return;
        L11:
            if (r1.length <= 0) goto L19;
            int r2 = 0;
        L13:
            AudienceStreamInfo[] r3 = this.audienceStreamInfos;
            if (r2 >= r3.length) goto L19;
            AudienceStreamInfo r5 = r3[r2];
            if (r5 == null) goto L18;
            r4.writeMessage(3, r5);
        L18:
            r2 = r2 + 1;
            goto L13
        }
    }

    public static final class AudienceStreamInfo extends h {
        private static volatile AudienceStreamInfo[] _emptyArray;
        public long[] joinStreamUids;
        public int mediaType;
        public long sid;
        public CommonSteamInfo[] streamInfos;
        public CommonSteamInfo[] streamInfosIncludeH265;

        public AudienceStreamInfo() {
            clear();
        }

        public static AudienceStreamInfo[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new AudienceStreamInfo[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static AudienceStreamInfo parseFrom(a r1) throws IOException {
            return new AudienceStreamInfo().mergeFrom(r1);
        }

        public static AudienceStreamInfo parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (AudienceStreamInfo) h.mergeFrom(new AudienceStreamInfo(), r1);
        }

        public AudienceStreamInfo clear() {
            this.sid = 0;
            this.joinStreamUids = k.EMPTY_LONG_ARRAY;
            this.streamInfos = CommonSteamInfo.emptyArray();
            this.mediaType = 0;
            this.streamInfosIncludeH265 = CommonSteamInfo.emptyArray();
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            long[] r2 = this.joinStreamUids;
            int r3 = 0;
            if (r2 != null) goto L8;
        L14:
            CommonSteamInfo[] r4 = this.streamInfos;
            if (r4 != null) goto L17;
        L25:
            int r5 = this.mediaType;
            if (r5 == 0) goto L28;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(4, r5);
        L28:
            CommonSteamInfo[] r6 = this.streamInfosIncludeH265;
            if (r6 != null) goto L31;
        L38:
            return r0;
        L31:
            if (r6.length <= 0) goto L38;
        L32:
            CommonSteamInfo[] r7 = this.streamInfosIncludeH265;
            if (r3 >= r7.length) goto L38;
            CommonSteamInfo r8 = r7[r3];
            if (r8 == null) goto L37;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(5, r8);
        L37:
            r3 = r3 + 1;
            goto L32
        L17:
            if (r4.length <= 0) goto L25;
            int r9 = 0;
        L19:
            CommonSteamInfo[] r10 = this.streamInfos;
            if (r9 >= r10.length) goto L25;
            CommonSteamInfo r11 = r10[r9];
            if (r11 == null) goto L24;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(3, r11);
        L24:
            r9 = r9 + 1;
            goto L19
        L8:
            if (r2.length <= 0) goto L14;
            int r12 = 0;
            int r13 = 0;
        L10:
            long[] r14 = this.joinStreamUids;
            if (r12 >= r14.length) goto L13;
            r13 = r13 + CodedOutputByteBufferNano.computeInt64SizeNoTag(r14[r12]);
            r12 = r12 + 1;
            goto L10
        L13:
            r0 = (r0 + r13) + (r14.length * 1);
            goto L14
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public AudienceStreamInfo mergeFrom(a r7) throws IOException {
        L2:
            int r0 = r7.readTag();
            if (r0 == 0) goto L77;
            if (r0 != 8) goto L7;
            this.sid = r7.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            int r1 = k.getRepeatedFieldArrayLength(r7, 16);
            long[] r2 = this.joinStreamUids;
            if (r2 != null) goto L68;
            int r3 = 0;
        L69:
            int r4 = r1 + r3;
            long[] r5 = new long[r4];
            if (r3 == 0) goto L73;
            System.arraycopy(r2, 0, r5, 0, r3);
        L73:
            if (r3 >= (r4 - 1)) goto L75;
            r5[r3] = r7.readInt64();
            r7.readTag();
            r3 = r3 + 1;
            goto L73
        L75:
            r5[r3] = r7.readInt64();
            this.joinStreamUids = r5;
            goto L2
        L68:
            r3 = r2.length;
            goto L69
        L9:
            if (r0 != 18) goto L11;
            int r6 = r7.pushLimit(r7.readRawVarint32());
            int r8 = r7.getPosition();
            int r9 = 0;
        L53:
            if (r7.getBytesUntilLimit() <= 0) goto L55;
            r7.readInt64();
            r9 = r9 + 1;
            goto L53
        L55:
            r7.rewindToPosition(r8);
            long[] r10 = this.joinStreamUids;
            if (r10 != null) goto L58;
            int r11 = 0;
        L59:
            int r12 = r9 + r11;
            long[] r13 = new long[r12];
            if (r11 == 0) goto L62;
            System.arraycopy(r10, 0, r13, 0, r11);
        L62:
            if (r11 >= r12) goto L64;
            r13[r11] = r7.readInt64();
            r11 = r11 + 1;
            goto L62
        L64:
            this.joinStreamUids = r13;
            r7.popLimit(r6);
            goto L2
        L58:
            r11 = r10.length;
            goto L59
        L11:
            if (r0 != 26) goto L13;
            int r14 = k.getRepeatedFieldArrayLength(r7, 26);
            CommonSteamInfo[] r15 = this.streamInfos;
            if (r15 != null) goto L43;
            int r16 = 0;
        L44:
            int r17 = r14 + r16;
            CommonSteamInfo[] r18 = new CommonSteamInfo[r17];
            if (r16 == 0) goto L48;
            System.arraycopy(r15, 0, r18, 0, r16);
        L48:
            if (r16 >= (r17 - 1)) goto L50;
            CommonSteamInfo r19 = new CommonSteamInfo();
            r18[r16] = r19;
            r7.readMessage(r19);
            r7.readTag();
            r16 = r16 + 1;
            goto L48
        L50:
            CommonSteamInfo r20 = new CommonSteamInfo();
            r18[r16] = r20;
            r7.readMessage(r20);
            this.streamInfos = r18;
            goto L2
        L43:
            r16 = r15.length;
            goto L44
        L13:
            if (r0 != 32) goto L15;
            int r21 = r7.readInt32();
            if (r21 == 0) goto L39;
            if (r21 == 1) goto L39;
            if (r21 == 2) goto L39;
            if (r21 != 3) goto L2;
        L39:
            this.mediaType = r21;
            goto L2
        L15:
            if (r0 != 42) goto L17;
            int r22 = k.getRepeatedFieldArrayLength(r7, 42);
            CommonSteamInfo[] r23 = this.streamInfosIncludeH265;
            if (r23 != null) goto L22;
            int r24 = 0;
        L23:
            int r25 = r22 + r24;
            CommonSteamInfo[] r26 = new CommonSteamInfo[r25];
            if (r24 == 0) goto L27;
            System.arraycopy(r23, 0, r26, 0, r24);
        L27:
            if (r24 >= (r25 - 1)) goto L29;
            CommonSteamInfo r27 = new CommonSteamInfo();
            r26[r24] = r27;
            r7.readMessage(r27);
            r7.readTag();
            r24 = r24 + 1;
            goto L27
        L29:
            CommonSteamInfo r28 = new CommonSteamInfo();
            r26[r24] = r28;
            r7.readMessage(r28);
            this.streamInfosIncludeH265 = r26;
            goto L2
        L22:
            r24 = r23.length;
            goto L23
        L17:
            if (k.parseUnknownField(r7, r0) == true) goto L2;
            return this;
        L77:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r7) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r7.writeInt64(1, r0);
        L5:
            long[] r1 = this.joinStreamUids;
            int r2 = 0;
            if (r1 != null) goto L8;
        L13:
            CommonSteamInfo[] r3 = this.streamInfos;
            if (r3 != null) goto L16;
        L24:
            int r4 = this.mediaType;
            if (r4 == 0) goto L27;
            r7.writeInt32(4, r4);
        L27:
            CommonSteamInfo[] r5 = this.streamInfosIncludeH265;
            if (r5 != null) goto L30;
        L37:
            super.writeTo(r7);
            return;
        L30:
            if (r5.length <= 0) goto L37;
        L31:
            CommonSteamInfo[] r6 = this.streamInfosIncludeH265;
            if (r2 >= r6.length) goto L37;
            CommonSteamInfo r8 = r6[r2];
            if (r8 == null) goto L36;
            r7.writeMessage(5, r8);
        L36:
            r2 = r2 + 1;
            goto L31
        L16:
            if (r3.length <= 0) goto L24;
            int r9 = 0;
        L18:
            CommonSteamInfo[] r10 = this.streamInfos;
            if (r9 >= r10.length) goto L24;
            CommonSteamInfo r11 = r10[r9];
            if (r11 == null) goto L23;
            r7.writeMessage(3, r11);
        L23:
            r9 = r9 + 1;
            goto L18
        L8:
            if (r1.length <= 0) goto L13;
            int r12 = 0;
        L10:
            long[] r13 = this.joinStreamUids;
            if (r12 >= r13.length) goto L13;
            r7.writeInt64(2, r13[r12]);
            r12 = r12 + 1;
            goto L10
        }
    }

    public static final class BatchGetLiveRoomInfoReqV2 extends h {
        private static volatile BatchGetLiveRoomInfoReqV2[] _emptyArray;
        public String[] streamRoomIds;

        public BatchGetLiveRoomInfoReqV2() {
            clear();
        }

        public static BatchGetLiveRoomInfoReqV2[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new BatchGetLiveRoomInfoReqV2[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static BatchGetLiveRoomInfoReqV2 parseFrom(a r1) throws IOException {
            return new BatchGetLiveRoomInfoReqV2().mergeFrom(r1);
        }

        public static BatchGetLiveRoomInfoReqV2 parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (BatchGetLiveRoomInfoReqV2) h.mergeFrom(new BatchGetLiveRoomInfoReqV2(), r1);
        }

        public BatchGetLiveRoomInfoReqV2 clear() {
            this.streamRoomIds = k.EMPTY_STRING_ARRAY;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            String[] r1 = this.streamRoomIds;
            if (r1 != null) goto L5;
            return r0;
        L5:
            if (r1.length <= 0) goto L19;
            int r2 = 0;
            int r3 = 0;
            int r4 = 0;
        L7:
            String[] r5 = this.streamRoomIds;
            if (r2 >= r5.length) goto L14;
            String r6 = r5[r2];
            if (r6 == null) goto L12;
            r4 = r4 + 1;
            r3 = r3 + CodedOutputByteBufferNano.computeStringSizeNoTag(r6);
        L12:
            r2 = r2 + 1;
            goto L7
        L14:
            return (r0 + r3) + (r4 * 1);
        L19:
            return r0;
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public BatchGetLiveRoomInfoReqV2 mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L20;
            if (r0 != 10) goto L7;
            int r1 = k.getRepeatedFieldArrayLength(r6, 10);
            String[] r2 = this.streamRoomIds;
            if (r2 != null) goto L12;
            int r3 = 0;
        L13:
            int r4 = r1 + r3;
            String[] r5 = new String[r4];
            if (r3 == 0) goto L17;
            System.arraycopy(r2, 0, r5, 0, r3);
        L17:
            if (r3 >= (r4 - 1)) goto L19;
            r5[r3] = r6.readString();
            r6.readTag();
            r3 = r3 + 1;
            goto L17
        L19:
            r5[r3] = r6.readString();
            this.streamRoomIds = r5;
            goto L2
        L12:
            r3 = r2.length;
            goto L13
        L7:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L20:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            String[] r0 = this.streamRoomIds;
            if (r0 != null) goto L5;
        L13:
            super.writeTo(r4);
            return;
        L5:
            if (r0.length <= 0) goto L13;
            int r1 = 0;
        L7:
            String[] r2 = this.streamRoomIds;
            if (r1 >= r2.length) goto L13;
            String r3 = r2[r1];
            if (r3 == null) goto L12;
            r4.writeString(1, r3);
        L12:
            r1 = r1 + 1;
            goto L7
        }
    }

    public static final class BatchGetLiveRoomInfoRespV2 extends h {
        private static volatile BatchGetLiveRoomInfoRespV2[] _emptyArray;
        public int code;
        public LiveRoomInfoV2[] liveRoomInfos;
        public String message;
        public long timestamp;

        public BatchGetLiveRoomInfoRespV2() {
            clear();
        }

        public static BatchGetLiveRoomInfoRespV2[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new BatchGetLiveRoomInfoRespV2[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static BatchGetLiveRoomInfoRespV2 parseFrom(a r1) throws IOException {
            return new BatchGetLiveRoomInfoRespV2().mergeFrom(r1);
        }

        public static BatchGetLiveRoomInfoRespV2 parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (BatchGetLiveRoomInfoRespV2) h.mergeFrom(new BatchGetLiveRoomInfoRespV2(), r1);
        }

        public BatchGetLiveRoomInfoRespV2 clear() {
            this.code = 0;
            this.message = "";
            this.liveRoomInfos = LiveRoomInfoV2.emptyArray();
            this.timestamp = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            LiveRoomInfoV2[] r2 = this.liveRoomInfos;
            if (r2 != null) goto L11;
        L19:
            long r3 = this.timestamp;
            if (r3 != 0) goto L22;
            return r0;
        L22:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(4, r3);
        L11:
            if (r2.length <= 0) goto L19;
            int r4 = 0;
        L13:
            LiveRoomInfoV2[] r5 = this.liveRoomInfos;
            if (r4 >= r5.length) goto L19;
            LiveRoomInfoV2 r6 = r5[r4];
            if (r6 == null) goto L18;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(3, r6);
        L18:
            r4 = r4 + 1;
            goto L13
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public BatchGetLiveRoomInfoRespV2 mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L29;
            if (r0 != 8) goto L7;
            this.code = r6.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r6.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            int r1 = k.getRepeatedFieldArrayLength(r6, 26);
            LiveRoomInfoV2[] r2 = this.liveRoomInfos;
            if (r2 != null) goto L19;
            int r3 = 0;
        L20:
            int r4 = r1 + r3;
            LiveRoomInfoV2[] r5 = new LiveRoomInfoV2[r4];
            if (r3 == 0) goto L24;
            System.arraycopy(r2, 0, r5, 0, r3);
        L24:
            if (r3 >= (r4 - 1)) goto L26;
            LiveRoomInfoV2 r7 = new LiveRoomInfoV2();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L24
        L26:
            LiveRoomInfoV2 r8 = new LiveRoomInfoV2();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.liveRoomInfos = r5;
            goto L2
        L19:
            r3 = r2.length;
            goto L20
        L11:
            if (r0 != 32) goto L13;
            this.timestamp = r6.readInt64();
            goto L2
        L13:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L29:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r6.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r6.writeString(2, this.message);
        L8:
            LiveRoomInfoV2[] r1 = this.liveRoomInfos;
            if (r1 != null) goto L11;
        L19:
            long r2 = this.timestamp;
            if (r2 == 0) goto L22;
            r6.writeInt64(4, r2);
        L22:
            super.writeTo(r6);
            return;
        L11:
            if (r1.length <= 0) goto L19;
            int r3 = 0;
        L13:
            LiveRoomInfoV2[] r4 = this.liveRoomInfos;
            if (r3 >= r4.length) goto L19;
            LiveRoomInfoV2 r5 = r4[r3];
            if (r5 == null) goto L18;
            r6.writeMessage(3, r5);
        L18:
            r3 = r3 + 1;
            goto L13
        }
    }

    public static final class CommonSteamInfo extends h {
        private static volatile CommonSteamInfo[] _emptyArray;
        public String configResolution;
        public int mediaProtocol;
        public int mediaType;
        public String streamDefinition;
        public String[] streamUrls;
        public int videoBitrate;
        public int videoCodec;
        public int videoFrameRate;
        public int videoHeight;
        public int videoWidth;

        public CommonSteamInfo() {
            clear();
        }

        public static CommonSteamInfo[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new CommonSteamInfo[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static CommonSteamInfo parseFrom(a r1) throws IOException {
            return new CommonSteamInfo().mergeFrom(r1);
        }

        public static CommonSteamInfo parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (CommonSteamInfo) h.mergeFrom(new CommonSteamInfo(), r1);
        }

        public CommonSteamInfo clear() {
            this.streamUrls = k.EMPTY_STRING_ARRAY;
            this.streamDefinition = "";
            this.mediaProtocol = 0;
            this.videoWidth = 0;
            this.videoHeight = 0;
            this.videoBitrate = 0;
            this.videoFrameRate = 0;
            this.mediaType = 0;
            this.configResolution = "";
            this.videoCodec = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            String[] r1 = this.streamUrls;
            if (r1 == null) goto L15;
            if (r1.length <= 0) goto L15;
            int r2 = 0;
            int r3 = 0;
            int r4 = 0;
        L7:
            String[] r5 = this.streamUrls;
            if (r2 >= r5.length) goto L13;
            String r6 = r5[r2];
            if (r6 == null) goto L12;
            r4 = r4 + 1;
            r3 = r3 + CodedOutputByteBufferNano.computeStringSizeNoTag(r6);
        L12:
            r2 = r2 + 1;
            goto L7
        L13:
            r0 = (r0 + r3) + (r4 * 1);
        L15:
            if (this.streamDefinition.equals("") == true) goto L17;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.streamDefinition);
        L17:
            int r7 = this.mediaProtocol;
            if (r7 == 0) goto L20;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(3, r7);
        L20:
            int r8 = this.videoWidth;
            if (r8 == 0) goto L23;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(4, r8);
        L23:
            int r9 = this.videoHeight;
            if (r9 == 0) goto L26;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(5, r9);
        L26:
            int r10 = this.videoBitrate;
            if (r10 == 0) goto L29;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(6, r10);
        L29:
            int r11 = this.videoFrameRate;
            if (r11 == 0) goto L32;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(7, r11);
        L32:
            int r12 = this.mediaType;
            if (r12 == 0) goto L36;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(8, r12);
        L36:
            if (this.configResolution.equals("") == true) goto L38;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(9, this.configResolution);
        L38:
            int r13 = this.videoCodec;
            if (r13 != 0) goto L41;
            return r0;
        L41:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(10, r13);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public CommonSteamInfo mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            switch(r0) {
                case 0: goto L45;
                case 10: goto L34;
                case 18: goto L33;
                case 24: goto L24;
                case 32: goto L23;
                case 40: goto L22;
                case 48: goto L21;
                case 56: goto L20;
                case 64: goto L13;
                case 74: goto L12;
                case 80: goto L7;
                default: goto L5;
            };
        L7:
            int r1 = r6.readInt32();
            if (r1 == 0) goto L11;
            if (r1 != 1) goto L2;
        L11:
            this.videoCodec = r1;
            goto L2
        L12:
            this.configResolution = r6.readString();
            goto L2
        L13:
            int r2 = r6.readInt32();
            if (r2 == 0) goto L19;
            if (r2 == 1) goto L19;
            if (r2 == 2) goto L19;
            if (r2 != 3) goto L2;
        L19:
            this.mediaType = r2;
            goto L2
        L20:
            this.videoFrameRate = r6.readInt32();
            goto L2
        L21:
            this.videoBitrate = r6.readInt32();
            goto L2
        L22:
            this.videoHeight = r6.readInt32();
            goto L2
        L23:
            this.videoWidth = r6.readInt32();
            goto L2
        L24:
            int r3 = r6.readInt32();
            if (r3 == 0) goto L32;
            if (r3 == 1) goto L32;
            if (r3 == 2) goto L32;
            if (r3 == 3) goto L32;
            if (r3 != 4) goto L2;
        L32:
            this.mediaProtocol = r3;
            goto L2
        L33:
            this.streamDefinition = r6.readString();
            goto L2
        L34:
            int r4 = k.getRepeatedFieldArrayLength(r6, 10);
            String[] r5 = this.streamUrls;
            if (r5 != null) goto L37;
            int r7 = 0;
        L38:
            int r8 = r4 + r7;
            String[] r9 = new String[r8];
            if (r7 == 0) goto L42;
            System.arraycopy(r5, 0, r9, 0, r7);
        L42:
            if (r7 >= (r8 - 1)) goto L44;
            r9[r7] = r6.readString();
            r6.readTag();
            r7 = r7 + 1;
            goto L42
        L44:
            r9[r7] = r6.readString();
            this.streamUrls = r9;
            goto L2
        L37:
            r7 = r5.length;
            goto L38
        L45:
            return this;
        L5:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            String[] r0 = this.streamUrls;
            if (r0 == null) goto L14;
            if (r0.length <= 0) goto L14;
            int r1 = 0;
        L7:
            String[] r2 = this.streamUrls;
            if (r1 >= r2.length) goto L14;
            String r3 = r2[r1];
            if (r3 == null) goto L12;
            r4.writeString(1, r3);
        L12:
            r1 = r1 + 1;
        L14:
            if (this.streamDefinition.equals("") == true) goto L16;
            r4.writeString(2, this.streamDefinition);
        L16:
            int r5 = this.mediaProtocol;
            if (r5 == 0) goto L19;
            r4.writeInt32(3, r5);
        L19:
            int r6 = this.videoWidth;
            if (r6 == 0) goto L22;
            r4.writeInt32(4, r6);
        L22:
            int r7 = this.videoHeight;
            if (r7 == 0) goto L25;
            r4.writeInt32(5, r7);
        L25:
            int r8 = this.videoBitrate;
            if (r8 == 0) goto L28;
            r4.writeInt32(6, r8);
        L28:
            int r9 = this.videoFrameRate;
            if (r9 == 0) goto L31;
            r4.writeInt32(7, r9);
        L31:
            int r10 = this.mediaType;
            if (r10 == 0) goto L35;
            r4.writeInt32(8, r10);
        L35:
            if (this.configResolution.equals("") == true) goto L37;
            r4.writeString(9, this.configResolution);
        L37:
            int r11 = this.videoCodec;
            if (r11 == 0) goto L40;
            r4.writeInt32(10, r11);
        L40:
            super.writeTo(r4);
        }
    }

    public static final class GetLiveRoomInfoReqV2 extends h {
        private static volatile GetLiveRoomInfoReqV2[] _emptyArray;
        public String streamRoomId;

        public GetLiveRoomInfoReqV2() {
            clear();
        }

        public static GetLiveRoomInfoReqV2[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetLiveRoomInfoReqV2[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetLiveRoomInfoReqV2 parseFrom(a r1) throws IOException {
            return new GetLiveRoomInfoReqV2().mergeFrom(r1);
        }

        public static GetLiveRoomInfoReqV2 parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetLiveRoomInfoReqV2) h.mergeFrom(new GetLiveRoomInfoReqV2(), r1);
        }

        public GetLiveRoomInfoReqV2 clear() {
            this.streamRoomId = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            if (this.streamRoomId.equals("") == false) goto L5;
            return r0;
        L5:
            return r0 + CodedOutputByteBufferNano.computeStringSize(1, this.streamRoomId);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetLiveRoomInfoReqV2 mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L10;
            if (r0 != 10) goto L7;
            this.streamRoomId = r3.readString();
            goto L2
        L7:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L10:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            if (this.streamRoomId.equals("") == true) goto L5;
            r3.writeString(1, this.streamRoomId);
        L5:
            super.writeTo(r3);
        }
    }

    public static final class GetLiveRoomInfoRespV2 extends h {
        private static volatile GetLiveRoomInfoRespV2[] _emptyArray;
        public int code;
        public LiveRoomInfoV2 liveRoomInfo;
        public String message;
        public long timestamp;

        public GetLiveRoomInfoRespV2() {
            clear();
        }

        public static GetLiveRoomInfoRespV2[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetLiveRoomInfoRespV2[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetLiveRoomInfoRespV2 parseFrom(a r1) throws IOException {
            return new GetLiveRoomInfoRespV2().mergeFrom(r1);
        }

        public static GetLiveRoomInfoRespV2 parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetLiveRoomInfoRespV2) h.mergeFrom(new GetLiveRoomInfoRespV2(), r1);
        }

        public GetLiveRoomInfoRespV2 clear() {
            this.code = 0;
            this.message = "";
            this.liveRoomInfo = null;
            this.timestamp = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            LiveRoomInfoV2 r2 = this.liveRoomInfo;
            if (r2 == null) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(3, r2);
        L11:
            long r3 = this.timestamp;
            if (r3 != 0) goto L14;
            return r0;
        L14:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(4, r3);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetLiveRoomInfoRespV2 mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L22;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            if (this.liveRoomInfo != null) goto L19;
            this.liveRoomInfo = new LiveRoomInfoV2();
        L19:
            r3.readMessage(this.liveRoomInfo);
            goto L2
        L11:
            if (r0 != 32) goto L13;
            this.timestamp = r3.readInt64();
            goto L2
        L13:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L22:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r6.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r6.writeString(2, this.message);
        L8:
            LiveRoomInfoV2 r1 = this.liveRoomInfo;
            if (r1 == null) goto L11;
            r6.writeMessage(3, r1);
        L11:
            long r2 = this.timestamp;
            if (r2 == 0) goto L14;
            r6.writeInt64(4, r2);
        L14:
            super.writeTo(r6);
        }
    }

    public static final class LiveInterconnectStreamInfo extends h {
        private static volatile LiveInterconnectStreamInfo[] _emptyArray;
        public int clientStreamStatus;
        public String extend;
        public int interconnectBzType;
        public int liveStatus;
        public int mediaType;
        public LpfLiveinterconnect.LivePositionInfo positionInfo;
        public long sid;
        public String streamRoomId;
        public LpfUser.UserInfo user;

        public LiveInterconnectStreamInfo() {
            clear();
        }

        public static LiveInterconnectStreamInfo[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LiveInterconnectStreamInfo[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LiveInterconnectStreamInfo parseFrom(a r1) throws IOException {
            return new LiveInterconnectStreamInfo().mergeFrom(r1);
        }

        public static LiveInterconnectStreamInfo parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LiveInterconnectStreamInfo) h.mergeFrom(new LiveInterconnectStreamInfo(), r1);
        }

        public LiveInterconnectStreamInfo clear() {
            this.sid = 0;
            this.streamRoomId = "";
            this.user = null;
            this.interconnectBzType = 0;
            this.extend = "";
            this.liveStatus = 0;
            this.positionInfo = null;
            this.mediaType = 0;
            this.clientStreamStatus = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L6:
            if (this.streamRoomId.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.streamRoomId);
        L8:
            LpfUser.UserInfo r2 = this.user;
            if (r2 == null) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(3, r2);
        L11:
            int r3 = this.interconnectBzType;
            if (r3 == 0) goto L15;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(4, r3);
        L15:
            if (this.extend.equals("") == true) goto L17;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(5, this.extend);
        L17:
            int r4 = this.liveStatus;
            if (r4 == 0) goto L20;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(6, r4);
        L20:
            LpfLiveinterconnect.LivePositionInfo r5 = this.positionInfo;
            if (r5 == null) goto L23;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(7, r5);
        L23:
            int r6 = this.mediaType;
            if (r6 == 0) goto L26;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(8, r6);
        L26:
            int r7 = this.clientStreamStatus;
            if (r7 != 0) goto L29;
            return r0;
        L29:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(9, r7);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LiveInterconnectStreamInfo mergeFrom(a r5) throws IOException {
        L2:
            int r0 = r5.readTag();
            if (r0 == 0) goto L57;
            if (r0 != 8) goto L7;
            this.sid = r5.readInt64();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.streamRoomId = r5.readString();
            goto L2
        L9:
            if (r0 == 26) goto L51;
            if (r0 != 32) goto L13;
            this.interconnectBzType = r5.readInt32();
            goto L2
        L13:
            if (r0 != 42) goto L15;
            this.extend = r5.readString();
            goto L2
        L15:
            if (r0 != 48) goto L17;
            int r1 = r5.readInt32();
            if (r1 == 0) goto L47;
            if (r1 != 1) goto L2;
        L47:
            this.liveStatus = r1;
            goto L2
        L17:
            if (r0 != 58) goto L19;
            if (this.positionInfo != null) goto L42;
            this.positionInfo = new LpfLiveinterconnect.LivePositionInfo();
        L42:
            h r2 = this.positionInfo;
        L54:
            r5.readMessage(r2);
            goto L2
        L19:
            if (r0 != 64) goto L21;
            int r3 = r5.readInt32();
            if (r3 == 0) goto L38;
            if (r3 == 1) goto L38;
            if (r3 == 2) goto L38;
            if (r3 != 3) goto L2;
        L38:
            this.mediaType = r3;
            goto L2
        L21:
            if (r0 != 72) goto L23;
            int r4 = r5.readInt32();
            if (r4 == 0) goto L30;
            if (r4 == 1) goto L30;
            if (r4 != 2) goto L2;
        L30:
            this.clientStreamStatus = r4;
            goto L2
        L23:
            if (k.parseUnknownField(r5, r0) == true) goto L2;
            return this;
        L51:
            if (this.user != null) goto L53;
            this.user = new LpfUser.UserInfo();
        L53:
            r2 = this.user;
            goto L54
        L57:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L6;
            r6.writeInt64(1, r0);
        L6:
            if (this.streamRoomId.equals("") == true) goto L8;
            r6.writeString(2, this.streamRoomId);
        L8:
            LpfUser.UserInfo r1 = this.user;
            if (r1 == null) goto L11;
            r6.writeMessage(3, r1);
        L11:
            int r2 = this.interconnectBzType;
            if (r2 == 0) goto L15;
            r6.writeInt32(4, r2);
        L15:
            if (this.extend.equals("") == true) goto L17;
            r6.writeString(5, this.extend);
        L17:
            int r3 = this.liveStatus;
            if (r3 == 0) goto L20;
            r6.writeInt32(6, r3);
        L20:
            LpfLiveinterconnect.LivePositionInfo r4 = this.positionInfo;
            if (r4 == null) goto L23;
            r6.writeMessage(7, r4);
        L23:
            int r5 = this.mediaType;
            if (r5 == 0) goto L26;
            r6.writeInt32(8, r5);
        L26:
            int r7 = this.clientStreamStatus;
            if (r7 == 0) goto L29;
            r6.writeInt32(9, r7);
        L29:
            super.writeTo(r6);
        }
    }

    public static final class LiveRoomInfoV2 extends h {
        private static volatile LiveRoomInfoV2[] _emptyArray;
        public int audienceCdnStatus;
        public AudienceLineStreamInfo[] audienceLineStreamInfos;
        public LpfLiveinfo.ChannelLiveInfo channelInfo;
        public String extend;
        public int liveBzType;
        public LiveInterconnectStreamInfo[] liveInterconnectStreamInfos;
        public LpfUser.UserInfo owUser;

        public LiveRoomInfoV2() {
            clear();
        }

        public static LiveRoomInfoV2[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LiveRoomInfoV2[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LiveRoomInfoV2 parseFrom(a r1) throws IOException {
            return new LiveRoomInfoV2().mergeFrom(r1);
        }

        public static LiveRoomInfoV2 parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LiveRoomInfoV2) h.mergeFrom(new LiveRoomInfoV2(), r1);
        }

        public LiveRoomInfoV2 clear() {
            this.liveBzType = 0;
            this.owUser = null;
            this.channelInfo = null;
            this.liveInterconnectStreamInfos = LiveInterconnectStreamInfo.emptyArray();
            this.audienceLineStreamInfos = AudienceLineStreamInfo.emptyArray();
            this.extend = "";
            this.audienceCdnStatus = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.liveBzType;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L5:
            LpfUser.UserInfo r2 = this.owUser;
            if (r2 == null) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(2, r2);
        L8:
            LpfLiveinfo.ChannelLiveInfo r3 = this.channelInfo;
            if (r3 == null) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(3, r3);
        L11:
            LiveInterconnectStreamInfo[] r4 = this.liveInterconnectStreamInfos;
            int r5 = 0;
            if (r4 == null) goto L23;
            if (r4.length <= 0) goto L23;
            int r6 = 0;
        L16:
            LiveInterconnectStreamInfo[] r7 = this.liveInterconnectStreamInfos;
            if (r6 >= r7.length) goto L23;
            LiveInterconnectStreamInfo r8 = r7[r6];
            if (r8 == null) goto L21;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(4, r8);
        L21:
            r6 = r6 + 1;
        L23:
            if (this.extend.equals("") == true) goto L25;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(6, this.extend);
        L25:
            AudienceLineStreamInfo[] r9 = this.audienceLineStreamInfos;
            if (r9 != null) goto L28;
        L35:
            int r10 = this.audienceCdnStatus;
            if (r10 != 0) goto L38;
            return r0;
        L38:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(8, r10);
        L28:
            if (r9.length <= 0) goto L35;
        L29:
            AudienceLineStreamInfo[] r11 = this.audienceLineStreamInfos;
            if (r5 >= r11.length) goto L35;
            AudienceLineStreamInfo r12 = r11[r5];
            if (r12 == null) goto L34;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(7, r12);
        L34:
            r5 = r5 + 1;
            goto L29
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LiveRoomInfoV2 mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L62;
            if (r0 != 8) goto L7;
            this.liveBzType = r6.readInt32();
            goto L2
        L7:
            if (r0 == 18) goto L57;
            if (r0 != 26) goto L11;
            if (this.channelInfo != null) goto L55;
            this.channelInfo = new LpfLiveinfo.ChannelLiveInfo();
        L55:
            h r1 = this.channelInfo;
        L60:
            r6.readMessage(r1);
            goto L2
        L11:
            if (r0 != 34) goto L13;
            int r2 = k.getRepeatedFieldArrayLength(r6, 34);
            LiveInterconnectStreamInfo[] r3 = this.liveInterconnectStreamInfos;
            if (r3 != null) goto L44;
            int r4 = 0;
        L45:
            int r5 = r2 + r4;
            LiveInterconnectStreamInfo[] r7 = new LiveInterconnectStreamInfo[r5];
            if (r4 == 0) goto L49;
            System.arraycopy(r3, 0, r7, 0, r4);
        L49:
            if (r4 >= (r5 - 1)) goto L51;
            LiveInterconnectStreamInfo r8 = new LiveInterconnectStreamInfo();
            r7[r4] = r8;
            r6.readMessage(r8);
            r6.readTag();
            r4 = r4 + 1;
            goto L49
        L51:
            LiveInterconnectStreamInfo r9 = new LiveInterconnectStreamInfo();
            r7[r4] = r9;
            r6.readMessage(r9);
            this.liveInterconnectStreamInfos = r7;
            goto L2
        L44:
            r4 = r3.length;
            goto L45
        L13:
            if (r0 != 50) goto L15;
            this.extend = r6.readString();
            goto L2
        L15:
            if (r0 != 58) goto L17;
            int r10 = k.getRepeatedFieldArrayLength(r6, 58);
            AudienceLineStreamInfo[] r11 = this.audienceLineStreamInfos;
            if (r11 != null) goto L32;
            int r12 = 0;
        L33:
            int r13 = r10 + r12;
            AudienceLineStreamInfo[] r14 = new AudienceLineStreamInfo[r13];
            if (r12 == 0) goto L37;
            System.arraycopy(r11, 0, r14, 0, r12);
        L37:
            if (r12 >= (r13 - 1)) goto L39;
            AudienceLineStreamInfo r15 = new AudienceLineStreamInfo();
            r14[r12] = r15;
            r6.readMessage(r15);
            r6.readTag();
            r12 = r12 + 1;
            goto L37
        L39:
            AudienceLineStreamInfo r16 = new AudienceLineStreamInfo();
            r14[r12] = r16;
            r6.readMessage(r16);
            this.audienceLineStreamInfos = r14;
            goto L2
        L32:
            r12 = r11.length;
            goto L33
        L17:
            if (r0 != 64) goto L19;
            int r17 = r6.readInt32();
            if (r17 == 0) goto L28;
            if (r17 == 1) goto L28;
            if (r17 != 2) goto L2;
        L28:
            this.audienceCdnStatus = r17;
            goto L2
        L19:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L57:
            if (this.owUser != null) goto L59;
            this.owUser = new LpfUser.UserInfo();
        L59:
            r1 = this.owUser;
            goto L60
        L62:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r5) throws IOException {
            int r0 = this.liveBzType;
            if (r0 == 0) goto L5;
            r5.writeInt32(1, r0);
        L5:
            LpfUser.UserInfo r1 = this.owUser;
            if (r1 == null) goto L8;
            r5.writeMessage(2, r1);
        L8:
            LpfLiveinfo.ChannelLiveInfo r2 = this.channelInfo;
            if (r2 == null) goto L11;
            r5.writeMessage(3, r2);
        L11:
            LiveInterconnectStreamInfo[] r3 = this.liveInterconnectStreamInfos;
            int r4 = 0;
            if (r3 == null) goto L23;
            if (r3.length <= 0) goto L23;
            int r6 = 0;
        L16:
            LiveInterconnectStreamInfo[] r7 = this.liveInterconnectStreamInfos;
            if (r6 >= r7.length) goto L23;
            LiveInterconnectStreamInfo r8 = r7[r6];
            if (r8 == null) goto L21;
            r5.writeMessage(4, r8);
        L21:
            r6 = r6 + 1;
        L23:
            if (this.extend.equals("") == true) goto L25;
            r5.writeString(6, this.extend);
        L25:
            AudienceLineStreamInfo[] r9 = this.audienceLineStreamInfos;
            if (r9 != null) goto L28;
        L35:
            int r10 = this.audienceCdnStatus;
            if (r10 == 0) goto L38;
            r5.writeInt32(8, r10);
        L38:
            super.writeTo(r5);
            return;
        L28:
            if (r9.length <= 0) goto L35;
        L29:
            AudienceLineStreamInfo[] r11 = this.audienceLineStreamInfos;
            if (r4 >= r11.length) goto L35;
            AudienceLineStreamInfo r12 = r11[r4];
            if (r12 == null) goto L34;
            r5.writeMessage(7, r12);
        L34:
            r4 = r4 + 1;
            goto L29
        }
    }

    public static final class UpdateLiveRoomInfoBroadcastV2 extends h {
        private static volatile UpdateLiveRoomInfoBroadcastV2[] _emptyArray;
        public LiveRoomInfoV2 liveRoomInfo;
        public long timestamp;

        public UpdateLiveRoomInfoBroadcastV2() {
            clear();
        }

        public static UpdateLiveRoomInfoBroadcastV2[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new UpdateLiveRoomInfoBroadcastV2[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static UpdateLiveRoomInfoBroadcastV2 parseFrom(a r1) throws IOException {
            return new UpdateLiveRoomInfoBroadcastV2().mergeFrom(r1);
        }

        public static UpdateLiveRoomInfoBroadcastV2 parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (UpdateLiveRoomInfoBroadcastV2) h.mergeFrom(new UpdateLiveRoomInfoBroadcastV2(), r1);
        }

        public UpdateLiveRoomInfoBroadcastV2 clear() {
            this.liveRoomInfo = null;
            this.timestamp = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            LiveRoomInfoV2 r1 = this.liveRoomInfo;
            if (r1 == null) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(1, r1);
        L5:
            long r2 = this.timestamp;
            if (r2 != 0) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(2, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public UpdateLiveRoomInfoBroadcastV2 mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 10) goto L7;
            if (this.liveRoomInfo != null) goto L15;
            this.liveRoomInfo = new LiveRoomInfoV2();
        L15:
            r3.readMessage(this.liveRoomInfo);
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.timestamp = r3.readInt64();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            LiveRoomInfoV2 r0 = this.liveRoomInfo;
            if (r0 == null) goto L5;
            r6.writeMessage(1, r0);
        L5:
            long r1 = this.timestamp;
            if (r1 == 0) goto L8;
            r6.writeInt64(2, r1);
        L8:
            super.writeTo(r6);
        }
    }
}
