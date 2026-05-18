import React from 'react';
import './Modal.css';

interface ShopModalProps {
  isOpen: boolean;
  onClose: () => void;
  userId: string;
  onSuccess: () => void;
}

const ShopModal: React.FC<ShopModalProps> = ({ isOpen, onClose, userId, onSuccess }) => {
  if (!isOpen) return null;

  const buyItem = async (itemId: string, currencyType: string, price: number) => {
    try {
      const url = `http://localhost:8080/api/v1/shop/buy`;
      const res = await fetch(url, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ userId, itemId, currencyType, price, quantity: 1 })
      });
      if (res.ok) {
        onSuccess();
        alert('Mua thành công!');
      } else {
        alert('Không đủ tiền hoặc lỗi!');
      }
    } catch (err) {
      console.error(err);
    }
  };

  return (
    <div className="modal-overlay">
      <div className="modal-content shop-modal">
        <h2 className="modal-title">Cửa Hàng Nông Dân</h2>
        <div className="shop-items">
          <div className="shop-item">
            <div className="item-icon">🍞</div>
            <div className="item-info">
              <h4>Thức ăn thường</h4>
              <p className="price gold-price">10 Vàng</p>
            </div>
            <button className="buy-btn" onClick={() => buyItem('FOOD_NORMAL', 'GOLD', 10)}>Mua</button>
          </div>
          <div className="shop-item">
            <div className="item-icon">🍔</div>
            <div className="item-info">
              <h4>Thức ăn Premium</h4>
              <p className="price gold-price">50 Vàng</p>
            </div>
            <button className="buy-btn" onClick={() => buyItem('FOOD_PREMIUM', 'GOLD', 50)}>Mua</button>
          </div>
          <div className="shop-item">
            <div className="item-icon">🧪</div>
            <div className="item-info">
              <h4>Thuốc tăng trưởng</h4>
              <p className="price gem-price">10 Ngọc</p>
            </div>
            <button className="buy-btn gem-btn" onClick={() => buyItem('GROWTH_POTION', 'GEM', 10)}>Mua</button>
          </div>
        </div>
        <button className="close-btn" onClick={onClose}>Đóng cửa hàng</button>
      </div>
    </div>
  );
};

export default ShopModal;
