import React from 'react';
import './Modal.css';

interface QuestModalProps {
  isOpen: boolean;
  onClose: () => void;
  quests: any[];
}

const QuestModal: React.FC<QuestModalProps> = ({ isOpen, onClose, quests }) => {
  if (!isOpen) return null;

  return (
    <div className="modal-overlay">
      <div className="modal-content quest-modal">
        <h2 className="modal-title">Bảng Nhiệm Vụ</h2>
        <div className="quest-items">
          {quests && quests.length > 0 ? (
            quests.map((q, idx) => (
              <div className="quest-item" key={idx}>
                <div className="item-icon">📜</div>
                <div className="item-info">
                  <h4>{q.templateId || 'Nhiệm vụ'}</h4>
                  <p className="price">
                    Tiến độ: {q.currentProgress} / {q.targetValue}
                  </p>
                </div>
                {q.status === 'COMPLETED' ? (
                  <button className="claim-btn">Nhận</button>
                ) : (
                  <button className="buy-btn" style={{ background: '#ccc', boxShadow: 'none' }} disabled>Chưa xong</button>
                )}
              </div>
            ))
          ) : (
            <div style={{ color: '#5D4037', fontStyle: 'italic', margin: '20px 0' }}>
              Hiện chưa có nhiệm vụ nào!
            </div>
          )}
        </div>
        <button className="close-btn" onClick={onClose}>Đóng bảng</button>
      </div>
    </div>
  );
};

export default QuestModal;
