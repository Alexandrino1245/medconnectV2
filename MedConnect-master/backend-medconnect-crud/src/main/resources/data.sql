-- Insert initial cost centers
INSERT INTO cost_centers (name, description, active) VALUES
('Clínica Central', 'Unidade principal da clínica médica', true),
('Laboratório', 'Setor de exames laboratoriais', true),
('Farmácia', 'Setor de dispensação de medicamentos', true),
('Administrativo', 'Área administrativa e gestão', true);

-- Insert sample revenues
INSERT INTO revenues (description, category, amount, date, cost_center_id) VALUES
('Consulta de Rotina - João Silva', 'CONSULTAS', 350.00, CURRENT_TIMESTAMP, 1),
('Exame de Sangue Completo', 'EXAMES', 120.00, CURRENT_TIMESTAMP, 2),
('Consulta Especializada - Cardiologia', 'CONSULTAS', 500.00, CURRENT_TIMESTAMP, 1),
('Vacina contra Gripe', 'VACINAS', 80.00, CURRENT_TIMESTAMP, 1);

-- Insert sample expenses
INSERT INTO expenses (description, category, amount, date, cost_center_id) VALUES
('Salários Médicos - Março', 'PESSOAL', 15000.00, CURRENT_TIMESTAMP, 1),
('Aluguel Clínica Central', 'INFRAESTRUTURA', 5000.00, CURRENT_TIMESTAMP, 1),
('Materiais de Laboratório', 'SUPRIMENTOS', 2500.00, CURRENT_TIMESTAMP, 2),
('Manutenção Equipamentos', 'INFRAESTRUTURA', 1200.00, CURRENT_TIMESTAMP, 1);