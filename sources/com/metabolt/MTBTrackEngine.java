package com.metabolt;

/* JADX INFO: loaded from: classes4.dex */
public interface MTBTrackEngine {

    public interface FaceShapePreviewDetectionHandler {
        int onPreviewDetectionResult(boolean r1);
    }

    public static final class MTTrackMode {
        public MTTrackMode() {
        }
    }

    public interface TrackFaceEmotionHandler {
        int onRecvTrackEmotionInfo(MTBFaceEmotion r1);
    }

    public interface TrackMusicBeatHandler {
        int onRecvTrackBetaInfo(MTBMusicBeatInfo r1);
    }

    public interface TrackMusicDanceHandler {
        int onRecvTrackDanceInfo(MTBMusicDanceInfo r1);
    }

    int applyAudioPCMData(byte[] r1, int r2, int r3, int r4, boolean r5);

    int applyFaceShapePreviewDetection(MetaBoltTypes.MTBFaceShapeData r1);

    int applyVideoData(MetaBoltTypes.MTBVideoFrame r1, boolean r2, int r3);

    MTBFaceShapeInfo detectFaceShapeFeature(MetaBoltTypes.MTBFaceShapeData r1);

    int startFaceShapePreviewDetection(FaceShapePreviewDetectionHandler r1);

    int startTrackFaceEmotion(int r1, TrackFaceEmotionHandler r2);

    int startTrackMusicBeat(String r1, TrackMusicBeatHandler r2);

    int startTrackMusicDance(String r1, TrackMusicDanceHandler r2);

    int stopFaceShapePreviewDetection();

    int stopTrackFaceEmotion();

    int stopTrackMusicBeat();

    int stopTrackMusicDance();

    int updateMusicPlayProgress(int r1, int r2);
}
